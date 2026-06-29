public class Item {
    private String productName;
    private int qty;
    private int unitPrice;

    public Item(String name, int qty, int unitPrice){
        this.productName = name;
        this.qty = qty;
        this.unitPrice = unitPrice;
    }

    public Item(String name, int unitPrice){
        this.productName = name;
        this.unitPrice = unitPrice;
        this.qty = 1;
    }

    public int price(){
        return this.unitPrice * this.qty;
    }
    
    public void increaseQuantity(){
        this.qty++;
    }

    public String toString(){
        return this.productName + ": " + this.qty;
    }
}
