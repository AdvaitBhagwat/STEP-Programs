import java.util.Scanner;

public class w2a3 {

    // Step b: Count character frequency
    public static Object[] countFrequency(String text) {
        char[] chars = new char[text.length()];
        int[] freq = new int[text.length()];
        int uniqueCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (chars[j] == c) {
                    freq[j]++;
                    found = true;
                    break;
                }
            }

            if (!found) {
                chars[uniqueCount] = c;
                freq[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        // Trim arrays to actual size
        char[] uniqueChars = new char[uniqueCount];
        int[] uniqueFreq = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = chars[i];
            uniqueFreq[i] = freq[i];
        }

        return new Object[]{uniqueChars, uniqueFreq};
    }

    // Step c: Generate compression codes
    public static String[][] generateCodes(char[] chars, int[] freq) {
        int n = chars.length;
        String[][] mapping = new String[n][2];

        // Assign short codes to high frequency
        // Example scheme: most frequent gets 1 char code, less frequent get longer
        for (int i = 0; i < n; i++) {
            mapping[i][0] = String.valueOf(chars[i]); // original char
            mapping[i][1] = generateCode(i);          // compressed code
        }
        return mapping;
    }

    // Helper: generate simple codes
    public static String generateCode(int index) {
        // Example: 0 -> "!", 1 -> "@", 2 -> "#", 3 -> "$", then numbers/letters
        String symbols = "!@#$%^&*()_+";
        if (index < symbols.length()) {
            return String.valueOf(symbols.charAt(index));
        } else {
            return "x" + index; // fallback code
        }
    }

    // Step d: Compress text
    public static String compressText(String text, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            String ch = String.valueOf(text.charAt(i));
            for (int j = 0; j < mapping.length; j++) {
                if (mapping[j][0].equals(ch)) {
                    sb.append(mapping[j][1]);
                    break;
                }
            }
        }
        return sb.toString();
    }

    // Step e: Decompress text
    public static String decompressText(String compressed, String[][] mapping) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < compressed.length()) {
            boolean found = false;

            for (int j = 0; j < mapping.length; j++) {
                String code = mapping[j][1];

                // Check if compressed substring starts with this code
                if (compressed.startsWith(code, i)) {
                    sb.append(mapping[j][0]);
                    i += code.length();
                    found = true;
                    break;
                }
            }

            if (!found) {
                // Invalid case: just break
                sb.append("?");
                i++;
            }
        }
        return sb.toString();
    }

    // Step f: Display analysis
    public static void displayAnalysis(String text, char[] chars, int[] freq, String[][] mapping,
                                       String compressed, String decompressed) {

        System.out.println("\n--- Character Frequency Table ---");
        System.out.printf("%-10s %-10s\n", "Char", "Frequency");
        for (int i = 0; i < chars.length; i++) {
            System.out.printf("%-10s %-10d\n", chars[i], freq[i]);
        }

        System.out.println("\n--- Compression Mapping ---");
        System.out.printf("%-10s %-10s\n", "Char", "Code");
        for (int i = 0; i < mapping.length; i++) {
            System.out.printf("%-10s %-10s\n", mapping[i][0], mapping[i][1]);
        }

        System.out.println("\n--- Compression Results ---");
        System.out.println("Original Text   : " + text);
        System.out.println("Compressed Text : " + compressed);
        System.out.println("Decompressed Text: " + decompressed);

        int originalSize = text.length();
        int compressedSize = compressed.length();
        double efficiency = (1 - (compressedSize / (double) originalSize)) * 100;

        System.out.println("\nCompression Efficiency: " + String.format("%.2f", efficiency) + "%");
    }

    // Main function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step a: User input
        System.out.print("Enter text to compress: ");
        String text = sc.nextLine();

        // Count frequency
        Object[] result = countFrequency(text);
        char[] chars = (char[]) result[0];
        int[] freq = (int[]) result[1];

        // Generate codes
        String[][] mapping = generateCodes(chars, freq);

        // Compress
        String compressed = compressText(text, mapping);

        // Decompress
        String decompressed = decompressText(compressed, mapping);

        // Display analysis
        displayAnalysis(text, chars, freq, mapping, compressed, decompressed);

        sc.close();
    }
}

