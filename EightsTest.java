/**
 * Test program to demonstrate the EightsCard and EightsHand classes.
 */
public class EightsTest {

    public static void main(String[] args) {
        // Create some EightsCards
        EightsCard card1 = new EightsCard(8, 0);  // 8 of Clubs
        EightsCard card2 = new EightsCard(5, 0);  // 5 of Clubs
        EightsCard card3 = new EightsCard(5, 1);  // 5 of Diamonds
        EightsCard card4 = new EightsCard(13, 2); // King of Hearts
        
        // Test the match method
        System.out.println("Testing card matching:");
        System.out.println(card1 + " matches " + card2 + ": " + card1.match(card2)); // true (8 always matches)
        System.out.println(card2 + " matches " + card3 + ": " + card2.match(card3)); // true (same rank)
        System.out.println(card2 + " matches " + card4 + ": " + card2.match(card4)); // false (different suit and rank)
        
        // Test the scoreCard method
        System.out.println("\nTesting card scoring:");
        System.out.println(card1 + " scores: " + card1.scoreCard() + " points"); // -20
        System.out.println(card2 + " scores: " + card2.scoreCard() + " points"); // -5
        System.out.println(card4 + " scores: " + card4.scoreCard() + " points"); // -10
        
        // Test the EightsHand
        System.out.println("\nTesting hand scoring:");
        EightsHand hand = new EightsHand("Test Hand");
        hand.addCard(card1);
        hand.addCard(card2);
        hand.addCard(card4);
        
        System.out.println("Hand total score: " + hand.scoreHand() + " points"); // -35
        
        // Display the hand
        hand.display();
    }
}