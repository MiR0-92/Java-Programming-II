import java.util.Scanner;

public class Store {
    private Warehouse warehouse;
    private Scanner scanner;

    public Store(Warehouse warehouse, Scanner scanner) {
        this.warehouse = warehouse;
        this.scanner = scanner;
    }

    public void shop(String customer) {
        ShoppingCart cart = new ShoppingCart();
        System.out.println("Welcome to the store " + customer);
        System.out.println("our selection:");

        for (String product : this.warehouse.products()) {
            System.out.println(product);
        }

        while (true) {
            System.out.println();
            System.out.println("what to put in the cart (press enter to go to register): ");
            String product = scanner.nextLine();
            if (product.isEmpty()) {
                System.out.println("Thank you for shopping from us!\nTotal: " + cart.price());
                break;
            }

            if (this.warehouse.products().contains(product)) {
                this.warehouse.take(product);
                cart.add(product, this.warehouse.price(product));
                System.out.println("Warehouse quantity left: " + this.warehouse.showQuantity(product));

            }
            System.out.println();
            System.out.println("your shoppingcart contents:");
            cart.print();
            System.out.println("total: " + cart.price());
        }
    }
}
