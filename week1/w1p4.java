import java.util.Arrays;
import java.util.Scanner;

public class w1p4 {
  public static String cleanInput(String input) {
    input = input.trim().replaceAll("\\s+", " ");
    return input.substring(0, 1).toUpperCase() + input.substring(1);
  }

  // Analyze text
  public static void analyzeText(String text) {
    int charCount = text.replace(" ", "").length();
    String[] words = text.split("\\s+");
    int wordCount = words.length;

    int sentenceCount = text.split("[.!?]").length;

    // Longest word
    String longest = "";
    for (String w : words) {
      if (w.length() > longest.length())
        longest = w;
    }

    // Most common character
    int[] freq = new int[256];
    for (char c : text.toCharArray()) {
      if (c != ' ')
        freq[c]++;
    }
    char mostCommon = ' ';
    int maxFreq = 0;
    for (int i = 0; i < 256; i++) {
      if (freq[i] > maxFreq) {
        maxFreq = freq[i];
        mostCommon = (char) i;
      }
    }

    System.out.println("\n=== TEXT ANALYSIS ===");
    System.out.println("Words: " + wordCount);
    System.out.println("Sentences: " + sentenceCount);
    System.out.println("Characters (no spaces): " + charCount);
    System.out.println("Longest word: " + longest);
    System.out.println("Most common character: " + mostCommon);
  }

  // Get words sorted
  public static String[] getWordsSorted(String text) {
    String cleaned = text.replaceAll("[^a-zA-Z ]", "");
    String[] words = cleaned.split("\\s+");
    Arrays.sort(words, String.CASE_INSENSITIVE_ORDER);
    return words;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("=== TEXT PROCESSOR ===");

    System.out.print("Enter a paragraph: ");
    String paragraph = sc.nextLine();

    paragraph = cleanInput(paragraph);
    analyzeText(paragraph);

    String[] sortedWords = getWordsSorted(paragraph);
    System.out.println("\nSorted Words:");
    for (String w : sortedWords)
      System.out.print(w + " ");
    System.out.println();

    System.out.print("\nEnter a word to search: ");
    String search = sc.nextLine();
    boolean found = false;
    for (String w : sortedWords) {
      if (w.equalsIgnoreCase(search)) {
        found = true;
        break;
      }
    }
    System.out.println("Word '" + search + "' found? " + found);

    sc.close();
  }

}
