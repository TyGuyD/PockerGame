import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void isFlush() {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.JACK, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.TEN, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.NINE, Card.Suit.HEARTS));
        Game game = new Game(hand);
        assertTrue(game.isFlush(), "The test hand should be a flush.");
    }

    @Test
    void isThreeOfAKind() {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.KING, Card.Suit.CLUBS));
        hand.add(new Card(Card.Face.KING, Card.Suit.SPADES));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.JACK, Card.Suit.HEARTS));
        Game game = new Game(hand);
        assertTrue(game.isThreeOfAKind(), "The test hand should be three of a kind.");
    }

    @Test
    void isFourOfAKind() {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.KING, Card.Suit.CLUBS));
        hand.add(new Card(Card.Face.KING, Card.Suit.SPADES));
        hand.add(new Card(Card.Face.KING, Card.Suit.DIAMONDS));
        hand.add(new Card(Card.Face.JACK, Card.Suit.HEARTS));
        Game game = new Game(hand);
        assertTrue(game.isFourOfAKind(), "The test hand should be four of a kind.");

    }

    @Test
    void isFullHouse() {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.KING, Card.Suit.CLUBS));
        hand.add(new Card(Card.Face.KING, Card.Suit.SPADES));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.CLUBS));
        Game game = new Game(hand);
        assertTrue(game.isFullHouse(), "The test hand should be a full house.");
    }

    @Test
    void rankHand() {
        ArrayList<Card> hand = new ArrayList<>();
        hand.add(new Card(Card.Face.KING, Card.Suit.HEARTS));
        hand.add(new Card(Card.Face.KING, Card.Suit.CLUBS));
        hand.add(new Card(Card.Face.KING, Card.Suit.SPADES));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.DIAMONDS));
        hand.add(new Card(Card.Face.QUEEN, Card.Suit.HEARTS));
        Game game = new Game(hand);
        assertTrue(game.rankHand().equals("Full House"), "The test hand should be ranked as a full house.");
    }
}