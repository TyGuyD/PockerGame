import java.util.ArrayList;

/**
 * Entry point for the Poker Hand Ranker application.
 * Builds a five-card hand and evaluates it using the {@link Game} class.
 */
public class Main {

    /**
     * Main method that constructs a five-card hand, evaluates it,
     * and prints the results of each hand check to the console.
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.KING, Card.Suit.CLUBS));
        hand.add(new Card(Card.Face.KING, Card.Suit.SPADES));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.DIAMONDS));
        hand.add(new Card(Card.Face.NINE, Card.Suit.HEARTS));

        Game game = new Game(hand);

        System.out.println("Flush: " + game.isFlush());
        System.out.println("Three of a Kind: " + game.isThreeOfAKind());
        System.out.println("Four of a Kind: " + game.isFourOfAKind());
        System.out.println("Full House: " + game.isFullHouse());
        System.out.println("Hand Rank: " + game.rankHand());
    }
}
