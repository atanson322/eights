/**
 * A specialized hand for the Crazy Eights game.
 * Extends Hand to provide game-specific functionality.
 */
public class EightsHand extends Hand {

    /**
     * Constructs an EightsHand with the given label.
     */
    public EightsHand(String label) {
        super(label);
    }

    /**
     * Calculates the total score (penalty points) for all cards in this hand.
     * Uses the scoreCard method if the card is an EightsCard, otherwise
     * applies the standard Crazy Eights scoring rules.
     */
    public int scoreHand() {
        int sum = 0;
        for (int i = 0; i < size(); i++) {
            Card card = getCard(i);
            
            // If it's an EightsCard, use its scoreCard method
            if (card instanceof EightsCard) {
                EightsCard eightsCard = (EightsCard) card;
                sum += eightsCard.scoreCard();
            } else {
                // Apply standard Crazy Eights scoring for regular cards
                int rank = card.getRank();
                if (rank == 8) {
                    sum -= 20;
                } else if (rank > 10) {
                    sum -= 10;
                } else {
                    sum -= rank;
                }
            }
        }
        return sum;
    }
}