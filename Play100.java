/**
 * Exercise 14.2 Implementation
 * Plays 100 games between different strategies and tracks wins.
 */
public class Play100 {
    
    /**
     * Runs a single game between two players and returns the winner.
     */
    public static Player runSingleGame(Player player1, Player player2) {
        // Create a new deck and shuffle
        Deck deck = new Deck("Game Deck");
        deck.shuffle();
        
        // Clear players' hands from previous games
        player1.getHand().dealAll(new Hand("temp"));
        player2.getHand().dealAll(new Hand("temp"));
        
        // Deal 5 cards to each player
        deck.deal(player1.getHand(), 5);
        deck.deal(player2.getHand(), 5);
        
        // Set up discard pile with one card
        Hand discardPile = new Hand("Discards");
        deck.deal(discardPile, 1);
        
        // Set up draw pile with remaining cards
        Hand drawPile = new Hand("Draw pile");
        deck.dealAll(drawPile);
        
        // Create a game context for the players
        GameContext gameContext = new GameContext(drawPile, discardPile);
        
        // Play the game
        Player currentPlayer = player1;
        while (!player1.getHand().isEmpty() && !player2.getHand().isEmpty()) {
            Card prev = discardPile.lastCard();
            Card played = currentPlayer.play(gameContext, prev);
            discardPile.addCard(played);
            
            // Switch players
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
        
        // Return winner (player with empty hand)
        return player1.getHand().isEmpty() ? player1 : player2;
    }
    
    /**
     * Helper class to provide game context to players.
     */
    static class GameContext extends Eights {
        private Hand drawPile;
        private Hand discardPile;
        
        public GameContext(Hand drawPile, Hand discardPile) {
            this.drawPile = drawPile;
            this.discardPile = discardPile;
        }
        
        @Override
        public Card drawCard() {
            if (drawPile.isEmpty()) {
                // Reshuffle: save top discard, move rest to draw pile, shuffle
                Card prev = discardPile.popCard();
                discardPile.dealAll(drawPile);
                discardPile.addCard(prev);
                drawPile.shuffle();
            }
            return drawPile.popCard();
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== EXERCISE 14.2: 100-GAME TOURNAMENT ===");
        System.out.println("BENHANCED Player vs Regular Player\n");
        
        // Create players
        Player strategicPlayer = new BestPlayer("Alex");
        Player regularPlayer = new Player("Bob");
        
        // Track wins
        int strategicWins = 0;
        int regularWins = 0;
        
        System.out.println("Playing 100 games...");
        
        // Play 100 games
        for (int gameNum = 1; gameNum <= 100; gameNum++) {
            Player winner = runSingleGame(strategicPlayer, regularPlayer);
            
            if (winner == strategicPlayer) {
                strategicWins++;
            } else {
                regularWins++;
            }
            
            // Show progress every 25 games
            if (gameNum % 25 == 0) {
                System.out.println("Games completed: " + gameNum + "/100");
                System.out.println("  Current standings - Strategic: " + strategicWins + 
                                 ", Regular: " + regularWins);
            }
        }
        
        // Display final results
        System.out.println("\n *** FINAL RESULTS ***");
        System.out.println("IBM MAINFRAME (BestPlayer) wins: " + strategicWins + 
                          " (" + String.format("%.1f", (strategicWins * 100.0 / 100)) + "%)");
        System.out.println("Regular Player wins: " + regularWins + 
                          " (" + String.format("%.1f", (regularWins * 100.0 / 100)) + "%)");
        
        // Determine overall winner
        if (strategicWins > regularWins) {
            System.out.println("\nWINNER: IBM MAINFRAME!");
            System.out.println("The BestPlayer strategy is more effective!");
        } else if (regularWins > strategicWins) {
            System.out.println("\nWINNER: Regular Player!");
            System.out.println("The regular strategy performed better!");
        } else {
            System.out.println("\nIt's a TIE!");
        }
        
        // Analysis
        System.out.println("\n *** STRATEGERY ANALYSIS *** ");
        System.out.println("BestPlayer Strategy: Plays highest penalty cards first");
        System.out.println("Regular Strategy: Plays first matching card found");
        System.out.println("Regular Player wins: " + regularWins + " games");
        System.out.println("IBM MAINFRAME WINS: " + strategicWins + " games");   
        System.out.println("Difference: " + Math.abs(strategicWins - regularWins) + " games");
    }
}
