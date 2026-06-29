import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Warehouse {
    private Map<String, Integer> warehouse;
    private Map<String, Integer> stock;

    public Warehouse() {
        this.warehouse = new HashMap<>();
        this.stock = new HashMap<>();
    }

    public void addProduct(String name, int price, int stock) {
        this.warehouse.put(name, price);
        this.stock.put(name, stock);
    }

    public int price(String product) {
        if (!this.warehouse.containsKey(product)) {
            return -99;
        }
        return this.warehouse.get(product);
    }

    public int stock(String product) {
        if (!this.stock.containsKey(product)) {
            return 0;
        }
        return this.stock.get(product);
    }

    public boolean take(String product) {
        
        if (this.stock.containsKey(product)) {
            int currentStock = this.stock.get(product);
            if (currentStock == 0){
                return false;
            }
            this.stock.put(product, currentStock-1);
            return true;
        }
        return false;
    }

    public Set<String> products(){
        return this.warehouse.keySet();
    }

    public int showQuantity(String product){
        return this.stock.getOrDefault(product, 0);
    }
}
