import java.util.Scanner;

public class w2a4 {

    // ---- Validation (b): ASCII-based checks ----
    private static String lastValidationError = "";

    public static boolean isValidExpression(String expr) {
        lastValidationError = "";
        if (expr == null || expr.trim().length() == 0) {
            lastValidationError = "Empty expression.";
            return false;
        }

        int paren = 0;
        char lastSig = 0; // last non-space char
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            int a = (int) c;

            // (b.i) allowed chars: digits 0-9, + - * / ( ) and space
            boolean isDigit = a >= 48 && a <= 57;
            boolean isSpace = a == 32;
            boolean isOp = (c == '+' || c == '-' || c == '*' || c == '/');
            boolean isOpen = c == '(';
            boolean isClose = c == ')';

            if (!(isDigit || isSpace || isOp || isOpen || isClose)) {
                lastValidationError = "Invalid character: '" + c + "'";
                return false;
            }

            if (isOpen) {
                paren++;
                // (b.ii) no implicit multiplication like "2(" or ")("
                if (isDigit(lastSig) || lastSig == ')') {
                    lastValidationError = "Missing operator before '('.";
                    return false;
                }
            } else if (isClose) {
                paren--;
                if (paren < 0) {
                    lastValidationError = "Unmatched ')'.";
                    return false;
                }
                // previous significant cannot be operator or '('
                if (isOperator(lastSig) || lastSig == '(') {
                    lastValidationError = "Empty or invalid '()' group.";
                    return false;
                }
            } else if (isOp) {
                // (b.ii) Operators placement: cannot end with operator; cannot chain except unary +/- allowed
                // Determine previous significant char
                char prev = lastSig;
                // '*' or '/' cannot be unary
                if ((c == '*' || c == '/') && (prev == 0 || prev == '(' || isOperator(prev))) {
                    lastValidationError = "Misplaced operator '" + c + "'.";
                    return false;
                }
                // If previous is operator, only allow unary + or - (next must be digit or '(' later)
                if (isOperator(prev) && (c == '+' || c == '-')) {
                    // allowed (unary), will be verified by parser later
                } else if (isOperator(prev)) {
                    lastValidationError = "Two operators in a row.";
                    return false;
                }
            }

            if (!isSpace) lastSig = c;
        }

        if (paren != 0) {
            lastValidationError = "Unmatched '('.";
            return false;
        }
        if (isOperator(lastSig)) {
            lastValidationError = "Expression ends with an operator.";
            return false;
        }
        return true;
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
    private static boolean isDigit(char c) {
        int a = (int) c;
        return a >= 48 && a <= 57;
    }

    // ---- Parsing (c): numbers/operators into arrays using charAt & substring ----
    static class Tokens {
        int[] nums;
        char[] ops;
        int nCount;
        int oCount;
        Tokens(int maxLen) {
            nums = new int[maxLen];
            ops = new char[maxLen];
            nCount = 0;
            oCount = 0;
        }
    }

    private static String removeSpaces(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((int)c != 32) sb.append(c); // keep non-space
        }
        return sb.toString();
    }

    // Parse expression WITHOUT parentheses. Supports unary +/-
    private static Tokens parseNoParen(String expr) {
        String s = removeSpaces(expr);
        Tokens t = new Tokens(s.length());
        int i = 0;

        while (i < s.length()) {
            // (c.i, c.ii) detect optional unary sign
            int sign = 1;
            if ((s.charAt(i) == '+' || s.charAt(i) == '-')) {
                // unary allowed at start or after an operator or '('
                char prev = prevNonSpace(s, i - 1);
                if (i == 0 || prev == '(' || isOperator(prev)) {
                    if (s.charAt(i) == '-') sign = -1;
                    i++;
                }
            }

            // next must be a number
            if (i >= s.length() || !isDigit(s.charAt(i))) {
                throw new IllegalArgumentException("Expected number at position " + i + " in '" + s + "'");
            }
            int start = i;
            while (i < s.length() && isDigit(s.charAt(i))) i++;
            int value = Integer.parseInt(s.substring(start, i)); // (c.iii)
            t.nums[t.nCount++] = sign * value;

            // read next operator if any
            if (i < s.length()) {
                char c = s.charAt(i);
                if (!isOperator(c)) {
                    throw new IllegalArgumentException("Expected operator at position " + i + " in '" + s + "'");
                }
                t.ops[t.oCount++] = c;
                i++;
            }
        }
        if (t.nCount != t.oCount + 1) {
            throw new IllegalArgumentException("Malformed expression: numbers/operators mismatch.");
        }
        return t;
    }

    private static char prevNonSpace(String s, int idx) {
        for (int i = idx; i >= 0; i--) {
            char c = s.charAt(i);
            if ((int)c != 32) return c;
        }
        return 0;
    }

    // ---- Evaluation (d): order of operations with step logging via StringBuilder ----
    private static int evaluateNoParen(String expr, StringBuilder steps) {
        Tokens t = parseNoParen(expr);

        // First pass: * and /
        int[] n2 = new int[t.nCount];
        char[] o2 = new char[t.oCount];
        int n2c = 0, o2c = 0;

        // seed first number
        n2[n2c++] = t.nums[0];

        for (int i = 0; i < t.oCount; i++) {
            char op = t.ops[i];
            int b = t.nums[i + 1];

            if (op == '*' || op == '/') {
                int a = n2[n2c - 1];
                if (op == '/') {
                    if (b == 0) throw new ArithmeticException("Division by zero.");
                    int res = a / b; // integer division
                    steps.append("Compute ").append(a).append(" / ").append(b).append(" = ").append(res).append("\n");
                    n2[n2c - 1] = res;
                } else { // *
                    int res = a * b;
                    steps.append("Compute ").append(a).append(" * ").append(b).append(" = ").append(res).append("\n");
                    n2[n2c - 1] = res;
                }
            } else {
                // keep + or -
                o2[o2c++] = op;
                n2[n2c++] = b;
            }
        }
        steps.append("After */ pass: ").append(buildExpr(n2, n2c, o2, o2c)).append("\n");

        // Second pass: + and -
        int result = n2[0];
        for (int i = 0; i < o2c; i++) {
            char op = o2[i];
            int b = n2[i + 1];
            int before = result;
            if (op == '+') result = result + b;
            else result = result - b;
            steps.append("Compute ").append(before).append(" ").append(op).append(" ").append(b)
                 .append(" = ").append(result).append("\n");
        }
        return result;
    }

    private static String buildExpr(int[] nums, int nCount, char[] ops, int oCount) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < nCount; i++) {
            sb.append(nums[i]);
            if (i < oCount) {
                sb.append(" ").append(ops[i]).append(" ");
            }
        }
        return sb.toString();
    }

    // ---- Parentheses handling (e) using lastIndexOf + indexOf ----
    private static int evaluateFull(String expr, StringBuilder steps) {
        steps.append("Original: ").append(expr).append("\n");
        String s = expr;

        // Resolve innermost parentheses repeatedly
        while (s.indexOf('(') != -1) {
            int start = s.lastIndexOf('(');                     // innermost '('
            int end = s.indexOf(')', start);                    // its matching ')'
            if (end == -1) throw new IllegalArgumentException("Unmatched '(' in expression.");

            String inside = s.substring(start + 1, end);
            StringBuilder innerSteps = new StringBuilder();
            int innerVal = evaluateNoParen(inside, innerSteps);
            steps.append("Evaluate (").append(inside).append(") = ").append(innerVal).append("\n");
            // Replace the "(inside)" with value
            s = s.substring(0, start) + innerVal + s.substring(end + 1);
            steps.append("Expression becomes: ").append(s).append("\n");
        }

        // No parentheses left
        int val = evaluateNoParen(s, steps);
        steps.append("Final Result: ").append(val).append("\n");
        return val;
    }

    // ---- Display (f): show original, steps, final, and validation ----
    private static void showCalculation(String expr) {
        System.out.println("========================================");
        System.out.println("Expression: " + expr);

        if (!isValidExpression(expr)) {
            System.out.println("Valid: false (" + lastValidationError + ")");
            return;
        } else {
            System.out.println("Valid: true");
        }

        StringBuilder steps = new StringBuilder();
        try {
            int result = evaluateFull(expr, steps);
            System.out.println("\n--- Steps ---");
            System.out.print(steps.toString());
            System.out.println("Result = " + result);
        } catch (Exception ex) {
            System.out.println("\nError during evaluation: " + ex.getMessage());
        }
    }

    // ---- Main (g): process multiple expressions with detailed steps ----
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many expressions? ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter expression " + i + ": ");
            String expr = sc.nextLine();
            showCalculation(expr);
        }
        sc.close();
    }
}
