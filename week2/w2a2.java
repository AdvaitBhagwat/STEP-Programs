import java.util.Scanner;
import java.util.Random;

public class w2a2 {

    // Method to count categories based on ASCII values
    public static int[] analyzeCharacters(String password) {
        int upper = 0, lower = 0, digits = 0, special = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            int ascii = (int) ch;

            if (ascii >= 65 && ascii <= 90) {
                upper++;
            } else if (ascii >= 97 && ascii <= 122) {
                lower++;
            } else if (ascii >= 48 && ascii <= 57) {
                digits++;
            } else if (ascii >= 33 && ascii <= 126) { 
                // other printable ASCII
                special++;
            }
        }
        return new int[]{upper, lower, digits, special};
    }

    // Method to calculate strength score
    public static int calculateScore(String password, int[] counts) {
        int score = 0;
        int length = password.length();

        // Length points
        if (length > 8) {
            score += (length - 8) * 2;
        }

        // Variety points
        if (counts[0] > 0) score += 10; // uppercase
        if (counts[1] > 0) score += 10; // lowercase
        if (counts[2] > 0) score += 10; // digits
        if (counts[3] > 0) score += 10; // special

        // Deduct for common patterns
        String lowerPass = password.toLowerCase();
        if (lowerPass.contains("123") || lowerPass.contains("abc") || lowerPass.contains("qwerty")) {
            score -= 10;
        }

        return score;
    }

    // Method to return strength level
    public static String getStrengthLevel(int score) {
        if (score <= 20) return "Weak";
        else if (score <= 50) return "Medium";
        else return "Strong";
    }

    // Method to generate strong password using StringBuilder
    public static String generatePassword(int length) {
        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{};:,.<>?/";

        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        // Ensure at least one from each category
        sb.append(upper.charAt(rand.nextInt(upper.length())));
        sb.append(lower.charAt(rand.nextInt(lower.length())));
        sb.append(digits.charAt(rand.nextInt(digits.length())));
        sb.append(special.charAt(rand.nextInt(special.length())));

        String all = upper + lower + digits + special;

        // Fill remaining characters
        for (int i = 4; i < length; i++) {
            sb.append(all.charAt(rand.nextInt(all.length())));
        }

        // Shuffle the characters
        char[] arr = sb.toString().toCharArray();
        for (int i = 0; i < arr.length; i++) {
            int j = rand.nextInt(arr.length);
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        return new String(arr);
    }

    // Method to display analysis in tabular format
    public static void displayAnalysis(String password, int[] counts, int score, String level) {
        System.out.printf("%-15s %-6d %-6d %-6d %-6d %-6d %-6d %-10s\n",
                password, password.length(), counts[0], counts[1], counts[2], counts[3], score, level);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take multiple passwords
        System.out.print("Enter number of passwords to analyze: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] passwords = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter password " + (i + 1) + ": ");
            passwords[i] = sc.nextLine();
        }

        // Display table header
        System.out.printf("%-15s %-6s %-6s %-6s %-6s %-6s %-6s %-10s\n",
                "Password", "Len", "Upper", "Lower", "Digit", "Spec", "Score", "Strength");
        System.out.println("--------------------------------------------------------------------------------");

        // Analyze each password
        for (String pwd : passwords) {
            int[] counts = analyzeCharacters(pwd);
            int score = calculateScore(pwd, counts);
            String level = getStrengthLevel(score);
            displayAnalysis(pwd, counts, score, level);
        }

        // Generate strong password
        System.out.print("\nEnter desired length for strong password: ");
        int len = sc.nextInt();
        String strongPwd = generatePassword(len);
        System.out.println("Generated Strong Password: " + strongPwd);

        sc.close();
    }
}

