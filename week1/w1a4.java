import java.util.Scanner;

public class w1a4 {
  public static String[][] frequency(String text) {
    int[] freq = new int[256];
    int n = text.length();

    for (int i = 0; i < n; i++) {
      freq[text.charAt(i)]++;
    }

    int count = 0;
    for (int i = 0; i < 256; i++)
      if (freq[i] > 0)
        count++;

    String[][] result = new String[count][2];
    int idx = 0;
    for (int i = 0; i < 256; i++) {
      if (freq[i] > 0) {
        result[idx][0] = "" + (char) i;
        result[idx][1] = "" + freq[i];
        idx++;
      }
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
