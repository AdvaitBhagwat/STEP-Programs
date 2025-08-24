import java.util.Scanner;

public class w1a7 {
  public static boolean isPalindromeIterative(String text) {
        int start = 0, end = text.length() - 1;
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    // Logic 2: Recursive
    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) return true;
        if (text.charAt(start) != text.charAt(end)) return false;
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    // Logic 3: Using reverse array
    public static boolean isPalindromeArray(String text) {
        char[] orig = text.toCharArray();
        char[] rev = new char[orig.length];
        for (int i = 0; i < orig.length; i++) rev[i] = text.charAt(orig.length - 1 - i);
        for (int i = 0; i < orig.length; i++) {
            if (orig[i] != rev[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Iterative check: " + isPalindromeIterative(str));
        System.out.println("Recursive check: " + isPalindromeRecursive(str, 0, str.length() - 1));
        System.out.println("Array check: " + isPalindromeArray(str));
        sc.close();
      }

}
