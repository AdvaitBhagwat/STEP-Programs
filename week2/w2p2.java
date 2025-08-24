import java.util.*;
public class w2p2 {
 public static String removePunctuation(String text) {
 return text.replaceAll("\\p{Punct}", ""); // regex for allpunctuation
 }
 public static String capitalizeWords(String text) {
 String[] words = text.split("\\s+");
 StringBuilder sb = new StringBuilder();
 for (String word : words) {
 if (!word.isEmpty()) {
 sb.append(Character.toUpperCase(word.charAt(0)))
 .append(word.substring(1).toLowerCase())
 .append(" ");
 }
 }
 return sb.toString().trim();
 }
 public static String reverseWords(String input) {
 String[] words = input.trim().split("\\s+");
 StringBuilder reversed = new StringBuilder();
 for (int i = words.length - 1; i >= 0; i--) {
 reversed.append(words[i]).append(" ");
 }
 return reversed.toString().trim();
 }
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.print("Enter a sentence: ");
 String input = sc.nextLine();
 System.out.println("Trimmed: " + input.trim());
 System.out.println("space -> underscore : " +
input.trim().replace(" ", "_"));
 System.out.println("after removing digits: " +
input.trim().replaceAll("\\d", ""));
 System.out.println("after spliting word []: " +
Arrays.toString(input.trim().split("\\s+")));
 System.out.println("Punctuation Removed: " +
removePunctuation(input));
 System.out.println("Capital Words : " + capitalizeWords(input));
 System.out.println("Reverse Order : " + reverseWords(input));
sc.close(); 
}
}

