public record Card(Suit suit, Rank rank) {
    enum Suit{HEARTS, DIAMONDS, CLUBS, SPADES}
    enum Rank{SIX, SEVEN, EIGHT,NINE,
        TEN,  JACK, QUEEN, KING, ACE}

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return rank.toString() + " " +  suit.toString();
    }
}
