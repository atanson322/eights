public class  BestPlayer extends Player {

// Construct a player.
public BestPlayer(String name) {
        super(name + " (Strategery)");
}

// calculate penalty points for cards

    private int getCardPenalty(Card card) {
        int rank = card.getRank();
        if (rank == 8) {
            return 20;
        } else if (rank > 10) {  // Jack, Queen, King
            return 10;
        } else {
            return rank;
        }
    }

//Strategy : Play 8 , then highest penalty card first
@Override
public Card play(Eights eights, Card prev) {
    Card card = findHighestPenaltyMatch(prev);
    if (card == null) {
        card = drawForMatch(eights, prev);
    }

    if (card.getRank() == 8) {
        System.out.println(getName() + " strategically plays an 8");
    } else {
        System.out.println(getName() + " strategically plays " + card);
    }

    return card;
}


    private Card findHighestPenaltyMatch(Card prev) {
        Card bestCard = null;
        int bestIndex = -1;
        int highestPenalty = -1;

        // Find the matching card with the highest penalty
        for (int i = 0; i < getHand().size(); i++) {
            Card card = getHand().getCard(i);
            if (cardMatches(card, prev)) {
                int penalty = getCardPenalty(card);
                if (penalty > highestPenalty) {
                    highestPenalty = penalty;
                    bestCard = card;
                    bestIndex = i;
                }
            }
        }
        
        // Remove and return the best card if found
        if (bestCard != null) {
            return getHand().popCard(bestIndex);
        }
        return null;
    }
}

