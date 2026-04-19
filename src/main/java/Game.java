import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents a poker game hand evaluator.
 * Accepts exactly five {@link Card} objects and determines
 * the rank of the hand among: Four of a Kind, Full House,
 * Flush, and Three of a Kind.
 */
public class Game {
    private final List<Card> hand;

    /**
     * Constructs a Game with the specified five-card hand.
     *
     * @param hand a {@link List} of exactly five {@link Card} objects
     * @throws IllegalArgumentException if the hand is null or does not contain exactly 5 cards
     */
    public Game(List<Card> hand) {
        if (hand == null || hand.size() != 5) {
            throw new IllegalArgumentException("Hand must contain exactly 5 cards.");
        }
        this.hand = hand;
    }

    /**
     * Determines whether the hand is a Flush (all five cards share the same suit).
     *
     * @return {@code true} if all cards have the same suit; {@code false} otherwise
     */
    public boolean isFlush() {
        Card.Suit firstSuit = hand.get(0).getSuit();
        for (Card card : hand) {
            if (card.getSuit() != firstSuit) {
                return false;
            }
        }
        return true;
    }

    /**
     * Determines whether the hand is Three of a Kind
     * (exactly three cards share the same face value, excluding Full House and Four of a Kind).
     *
     * @return {@code true} if the hand contains exactly three of a kind; {@code false} otherwise
     */
    public boolean isThreeOfAKind() {
        Map<Card.Face, Integer> counts = faceCounts();
        boolean hasThree = counts.containsValue(3);
        return hasThree && !isFullHouse() && !isFourOfAKind();
    }

    /**
     * Determines whether the hand is Four of a Kind
     * (four cards share the same face value).
     *
     * @return {@code true} if the hand contains four of a kind; {@code false} otherwise
     */
    public boolean isFourOfAKind() {
        return faceCounts().containsValue(4);
    }

    /**
     * Determines whether the hand is a Full House
     * (three cards of one face value and two cards of another face value).
     *
     * @return {@code true} if the hand is a full house; {@code false} otherwise
     */
    public boolean isFullHouse() {
        Map<Card.Face, Integer> counts = faceCounts();
        return counts.containsValue(3) && counts.containsValue(2);
    }

    /**
     * Evaluates and returns the best rank of the current hand
     * among the supported hand types.
     *
     * @return a {@link String} describing the best matching hand rank,
     *         or {@code "No ranked hand"} if no supported rank is matched
     */
    public String rankHand() {
        if (isFourOfAKind()) return "Four of a Kind";
        if (isFullHouse()) return "Full House";
        if (isFlush()) return "Flush";
        if (isThreeOfAKind()) return "Three of a Kind";
        return "No ranked hand";
    }

    /**
     * Counts the occurrences of each face value in the hand.
     *
     * @return a {@link Map} with {@link Card.Face} keys and occurrence counts as values
     */
    private Map<Card.Face, Integer> faceCounts() {
        Map<Card.Face, Integer> counts = new HashMap<>();
        for (Card card : hand) {
            counts.put(card.getFace(), counts.getOrDefault(card.getFace(), 0) + 1);
        }
        return counts;
    }
}
