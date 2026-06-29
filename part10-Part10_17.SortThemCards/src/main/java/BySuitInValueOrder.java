import java.util.Comparator;

public class BySuitInValueOrder implements Comparator<Card> {

    public int compare(Card card1, Card card2){
        int card = card1.getSuit().ordinal() - card2.getSuit().ordinal();
        if (card == 0){
            return card1.getValue() - card2.getValue();
        }
        return card;
    }
}
