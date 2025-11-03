/**
 * A specialized card for the Crazy Eights game.
 * Extends Card to provide game-specific functionality.
 */
public class EightsCard extends Card {

    /**
     * Constructs an EightsCard with default rank and suit.
     */
    public EightsCard() {
        super();
    }

    /**
     * Constructs an EightsCard with the given rank and suit.
     */
    public EightsCard(int rank, int suit) {
        super(rank, suit);
    }

    /**
     * Checks whether this card matches another card according to Crazy Eights rules.
     * Two cards match if they have the same suit, same rank, or if this card is an 8.
     */
    public boolean match(Card other) {
        return this.getSuit() == other.getSuit()
            || this.getRank() == other.getRank()
            || this.getRank() == 8;
    }

    /**
     * Calculates the score (penalty points) for this card in Crazy Eights.
     * 8s are worth -20 points, face cards (J, Q, K) are worth -10 points,
     * and other cards are worth their rank in negative points.
     */
    public int scoreCard() {
        int rank = this.getRank();
        if (rank == 8) {
            return -20;
        } else if (rank > 10) {
            return -10;
        } else {
            return -rank;
        }
    }
}