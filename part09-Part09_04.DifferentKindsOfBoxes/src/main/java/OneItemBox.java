import java.util.ArrayList;

public class OneItemBox extends Box {

    private ArrayList<Item> box;

    public OneItemBox() {
        this.box = new ArrayList<>();
    }

    public void add(Item item) {

        if (this.box.size() < 1) {
            this.box.add(item);
        } else {
            return;
        }
    }

    public boolean isInBox(Item item) {
        if (this.box.isEmpty()) {
            return false;
        } else if (item.getName().equals(this.box.get(0).getName())) {
            return true;
        }

        return false;
    }
}
