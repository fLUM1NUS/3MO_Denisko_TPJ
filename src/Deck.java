import java.util.*;

public class Deck {
    private List<Card> cards = new ArrayList<>();
    public Deck() {
        for (Card.Suit suit : Card.Suit.values()) {
            for (Card.Rank rank : Card.Rank.values()) {
                cards.add(new Card(suit, rank));
            }
        }
    }
    public int size() {
        return cards.size();
    }
    public void shuffle() {
        Collections.shuffle(cards);
    }
    public Card deal() {
        if (cards.isEmpty()) {
            throw new NoSuchElementException("No such card");
        }
        return cards.remove(cards.size() - 1);
    }
    public void dealTo(Collection<Card> target) {
        if (target == null) {
            throw new NullPointerException("target is null");
        }
        target.add(deal());
    }
    public boolean returnCard(Card card) {
        if (card == null) {
            throw new NullPointerException("card is null");
        }
        if (cards.contains(card)) {
            return false;
        }
        cards.add(card);
        return true;
    }
}
