import java.util.Scanner;

public class w1a3 {
  public static char firstNonRepeating(String text) {
    int[] freq = new int[256];
    int n = text.length();

    for (int i = 0; i < n; i++) {
      freq[text.charAt(i)]++;
    }
    for (int i = 0; i < n; i++) {
      if (freq[text.charAt(i)] == 1)
        return text.charAt(i);
    }
    return '\0'; // if none
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter string: ");
    String str = sc.nextLine();

    char res = firstNonRepeating(str);
    if (res == '\0')
      System.out.println("No non-repeating character");
    else
      System.out.println("First non-repeating character: " + res);
    sc.close();
  }

}
