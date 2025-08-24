public class w1p1 {
    public static void main(String[] args) {
        // 1. Using String literal
        String str1 = "Java Programming";

        // 2. Using new String() constructor
        String str2 = new String("Java Programming");

        // 3. Using character array
        char[] chars = {'J','a','v','a',' ','P','r','o','g','r','a','m','m','i','n','g'};
        String str3 = new String(chars);

        // Comparing strings
        System.out.println("Using == comparison:");
        System.out.println("str1 == str2? " + (str1 == str2));
        System.out.println("str1 == str3? " + (str1 == str3));

        System.out.println("\nUsing .equals() comparison:");
        System.out.println("str1.equals(str2)? " + str1.equals(str2));
        System.out.println("str1.equals(str3)? " + str1.equals(str3));

        System.out.println("\nExplanation:");
        System.out.println("== compares memory references, .equals() compares content.");

        // Escape sequences
        String quote = "Programming Quote:\n\"Code is poetry\" - Unknown\nPath: C:\\Java\\Projects";
        System.out.println("\n" + quote);
    }
}
