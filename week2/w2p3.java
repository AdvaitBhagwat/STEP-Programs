import java.util.Scanner;

public class w2p3 {
  public static String classifyCharacter(char ch) {
    if (Character.isUpperCase(ch))
      return "Uppercase Letter";
    else if (Character.isLowerCase(ch))
      return "Lowercase Letter";
    else if (Character.isDigit(ch))
      return "Digit";
    else
      return "Special Character";
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a string: ");
    String input = sc.nextLine();
    for (int i = 0; i < input.length(); i++) {
      char ch = input.charAt(i);
      System.out.println("Character: " + ch + " | ASCII: " + (int) ch + " | Type: " + classifyCharacter(ch));
    }
    sc.close();
  }
}