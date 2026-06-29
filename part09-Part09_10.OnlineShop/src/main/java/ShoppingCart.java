import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private Map<String, Item> shoppingCart;

    public ShoppingCart() {
        this.shoppingCart = new HashMap<>();
    }

    public void add(String product, int price) {
        if (this.shoppingCart.containsKey(product)) {
            this.shoppingCart.get(product).increaseQuantity();
            return;
        }
        this.shoppingCart.put(product, new Item(product, price));
    }

    public int price() {
        int sum = 0;
        for (Item itemPrice : this.shoppingCart.values()) {
            sum = sum + itemPrice.price();

        }
        return sum;
    }

    public void print(){
        for(Item item : shoppingCart.values()){
            System.out.println(item.toString());
        }
    }
}
