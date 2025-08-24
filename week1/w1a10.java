import java.util.Scanner;

public class w1a10 {
      static String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
    static String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};

    public static String[] initDeck() {
        int n = suits.length * ranks.length;
        String[] deck = new String[n];
        int idx=0;
        for (String s: suits) {
            for (String r: ranks) {
                deck[idx++] = r + " of " + s;
            }
        }
        return deck;
    }

    public static void shuffleDeck(String[] deck) {
        int n = deck.length;
        for (int i=0;i<n;i++) {
            int rand = i + (int)(Math.random()*(n-i));
            String temp = deck[i];
            deck[i] = deck[rand];
            deck[rand] = temp;
        }
    }

    public static String[][] distribute(String[] deck, int nCards, int players) {
        if (nCards % players != 0) return null;
        int cardsEach = nCards/players;
        String[][] result = new String[players][cardsEach];

        int idx=0;
        for (int p=0;p<players;p++) {
            for (int c=0;c<cardsEach;c++) {
                result[p][c] = deck[idx++];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of cards to distribute: ");
        int n = sc.nextInt();
        System.out.print("Enter number of players: ");
        int players = sc.nextInt();

        String[] deck = initDeck();
        shuffleDeck(deck);

        String[][] res = distribute(deck, n, players);
        if (res==null) {
            System.out.println("Cards cannot be evenly distributed.");
        } else {
            for (int i=0;i<players;i++) {
                System.out.println("Player "+(i+1)+": ");
                for (String card: res[i]) System.out.println("   "+card);
            }
        }
        sc.close();
    }
}
