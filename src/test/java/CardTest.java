import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CardTest {

    @Test
    void getFace() {
        Card testCard = new Card(Card.Face.ACE, Card.Suit.SPADES);
        assertEquals(Card.Face.ACE, testCard.getFace());
    }

    @Test
    void getSuit() {
        Card testCard = new Card(Card.Face.ACE, Card.Suit.SPADES);
        assertEquals(Card.Suit.SPADES, testCard.getSuit());
    }
}