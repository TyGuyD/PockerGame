/**
 * Represents a single playing card with a face value and a suit.
 */
public class Card {

    /**
     * Represents the face value of a playing card.
     */
    public enum Face {
        TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN,
        JACK, QUEEN, KING, ACE
    }

    /**
     * Represents the suit of a playing card.
     */
    public enum Suit {
        CLUBS, DIAMONDS, HEARTS, SPADES
    }

    private final Face face;
    private final Suit suit;

    /**
     * Constructs a Card with the specified face and suit.
     *
     * @param face the face value of the card
     * @param suit the suit of the card
     */
    public Card(Face face, Suit suit) {
        this.face = face;
        this.suit = suit;
    }

    /**
     * Returns the face value of this card.
     *
     * @return the {@link Face} of this card
     */
    public Face getFace() {
        return face;
    }

    /**
     * Returns the suit of this card.
     *
     * @return the {@link Suit} of this card
     */
    public Suit getSuit() {
        return suit;
    }
}