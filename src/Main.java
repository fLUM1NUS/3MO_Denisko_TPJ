void main() {
    Deck deck = new Deck();
    deck.shuffle();

    List<Card> a = new ArrayList<>();
    deck.dealTo(a);
    deck.dealTo(a);
    deck.dealTo(a);
    System.out.println(a);
    Card card1 = a.remove(0);
    System.out.println(card1);
}
