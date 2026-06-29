import java.util.ArrayList;
import java.util.Comparator;

public class Hand implements Comparable<Hand> {
    private ArrayList<Card> cards;

    public Hand() {
        this.cards = new ArrayList<>();
    }

    public void add(Card card) {
        this.cards.add(card);
    }

    public void print() {
        this.cards.stream().forEach(card -> System.out.println(card));
    }

    public void sort() {
        this.cards.stream().sorted((c1, c2) -> {
            return c1.compareTo(c2);
        }).forEach(card -> System.out.println(card));
    }

    @Override
    public int compareTo(Hand otherHand) {
        int hand1 = this.cards.stream().mapToInt(card -> card.getValue()).sum();
        int hand2 = otherHand.cards.stream().mapToInt(card -> card.getValue()).sum();

        return hand1 - hand2;
    }

    public void sortBySuit() {
        this.cards.stream().sorted((card1, card2) -> {
            int cards = card1.getSuit().ordinal() - card2.getSuit().ordinal();
            if (cards == 0) {
                return card1.getValue() - card2.getValue();
            }
            return cards;
        }).forEach(card -> System.out.println(card));
    }
}
