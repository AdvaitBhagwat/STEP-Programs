import java.util.Scanner;

public class w1a2 {
  public static int findLength(String text) {
    int len = 0;
    try {
      while (true) {
        text.charAt(len);
        len++;
      }
    } catch (Exception e) {
    }
    return len;
  }

  // Method to find unique characters
  public static char[] uniqueCharacters(String text) {
    int n = findLength(text);
    char[] temp = new char[n];
    int count = 0;

    for (int i = 0; i < n; i++) {
      char c = text.charAt(i);
      boolean unique = true;
      for (int j = 0; j < i; j++) {
        if (text.charAt(j) == c) {
          unique = false;
          break;
        }
      }
      if (unique) {
        temp[count++] = c;
      }
    }

    char[] result = new char[count];
    for (int i = 0; i < count; i++)
      result[i] = temp[i];
    return result;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter string: ");
    String str = sc.nextLine();

    char[] res = uniqueCharacters(str);
    System.out.print("Unique characters: ");

    for (char c : res)
      System.out.print(c + " ");
    sc.close();
  }

}
