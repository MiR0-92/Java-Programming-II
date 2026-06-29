import java.util.ArrayList;
import java.util.HashMap;

public class BoxWithMaxWeight extends Box {
    private int capacity;
    private ArrayList<Item> box;

    public BoxWithMaxWeight(int capacity) {
        this.capacity = capacity;
        this.box = new ArrayList<>();
    }

    public void add(Item item) {
        if (item.getWeight() <= this.capacity) {
            this.box.add(item);
            this.capacity -= item.getWeight();
        } else {
            return;
        }
    }

    public boolean isInBox(Item item) {
        for (Item itemInTheBox : box) {
            if(itemInTheBox.getName().equals(item.getName())){
                return true;
            }
        }
        return false;
    }
}
