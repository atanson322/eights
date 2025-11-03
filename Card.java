public class Card implements Comparable<Card> {

    private final int rank;
    private final int suit;

    public Card() {
        rank = 0;
        suit = 0;
    } // end-default constructor

    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    } // end-constructor

    public static final String[] RANKS = {
        null, "Ace", "2", "3", "4", "5", "6", "7",
        "8", "9", "10", "Jack", "Queen", "King"};

    public static final String[] SUITS = {
        "Clubs", "Diamonds", "Hearts", "Spades"};

    @Override
    public String toString() {
            return RANKS[this.rank] + " of " + SUITS[this.suit];
    } // end-toString

    public boolean equals(Card that) {
        return this.rank == that.rank
               && this.suit == that.suit;
    } // end-equals

    @Override
    public int compareTo(Card that) {
        // 12.2 - - - 
        int thisRank, thatRank;
        thisRank = this.getRank();
        thatRank = that.getRank();
        if (thisRank == 1) thisRank = 20;
        if (thatRank == 1) thatRank = 20;

        if (this.suit < that.suit) {
                return -1;
            } 
            if (this.suit > that.suit) {
                return 1;
            }
            if (thisRank < thatRank) {
                return -1;
            }
            if (thisRank > thatRank) {
                return 1;
            }
            return 0;
     } // end-compareTo

    public int getRank() {
        return this.rank;
    }

    public int getSuit() {
        return this.suit;
    }


    // suit Histogram Method
    public static int[] suitHist(Card[] hand) {
        int[] hist = new int[4];
        for (int i = 0; i < hand.length; i++) {
            hist[hand[i].getSuit()] = hist[hand[i].getSuit()] + 1;
        }
        return hist;
    }

    // Returns true if the hand contains a flush (5 or more cards of the same suit)
    public static boolean hasFlush(Card[] hand) {
        int[] hist = suitHist(hand);
        for (int count : hist) {
            if (count >= 5) {
                return true;
            }
        }
        return false;
    }
} // end-class Card
