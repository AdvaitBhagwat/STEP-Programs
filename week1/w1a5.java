import java.util.Scanner;

public class w1a5 {
  public static char[] uniqueCharacters(String text) {
    int n = text.length();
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
      if (unique)
        temp[count++] = c;
    }

    char[] res = new char[count];
    for (int i = 0; i < count; i++)
      res[i] = temp[i];
    return res;
  }

  public static String[][] frequency(String text) {
    int[] freq = new int[256];
    for (int i = 0; i < text.length(); i++)
      freq[text.charAt(i)]++;

    char[] uniq = uniqueCharacters(text);
    String[][] result = new String[uniq.length][2];
    for (int i = 0; i < uniq.length; i++) {
      result[i][0] = "" + uniq[i];
      result[i][1] = "" + freq[uniq[i]];
    }
    return result;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter string: ");
    String str = sc.nextLine();

    String[][] res = frequency(str);
    System.out.println("Character | Frequency");
    for (String[] row : res)
      System.out.println("   " + row[0] + "      |    " + row[1]);
    sc.close();
  }

}
