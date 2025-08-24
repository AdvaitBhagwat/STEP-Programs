public class w2p1 {
 public static int vowelcount(String text){
 int count = 0;
 text = text.toLowerCase();
 for(int i=0;i<text.length();i++){
 char ch = text.charAt(i);
 if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u'){
 count++;
 }
 }
 return count;
 }
 public static void findAllOccurrences(String text, char target) {
 for (int i = 0; i < text.length(); i++) {
 if (text.charAt(i) == target) {
 System.out.print(i + " ");
 }
 }
 System.out.println();
 }
 public static void main(String[] args) {
 String sampleText = " Java Programming is Fun and Challenging! ";
 System.out.println("Java Programming is Fun and Challenging! ");
 System.out.println("Original length : " + sampleText.length());
 System.out.println("Trimmed length : " +
sampleText.trim().length());
 System.out.println("Character at index 5 : " +
sampleText.charAt(5));
 System.out.println("Substring : " + sampleText.substring(6, 17));
 System.out.println("index of fun : " + sampleText.indexOf("Fun"));
 System.out.println("Contains Java or not : " +
sampleText.contains("Java"));
 System.out.println("Starts with 'Java': " +
sampleText.trim().startsWith("Java"));
 System.out.println("Ends with ! : " + sampleText.endsWith("!"));
 System.out.println("Uppercase: " + sampleText.toUpperCase());
 System.out.println("Lowercase: " + sampleText.toLowerCase());
 System.out.println("Total vowels: " +vowelcount(sampleText));
 System.out.print("Occurrences of 'a': ");
 findAllOccurrences(sampleText, 'a');
 }
}

