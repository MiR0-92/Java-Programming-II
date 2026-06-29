
public class Main {

    public static void main(String[] args) {
        // You can test your program here
        BoxWithMaxWeight coffeeBox = new BoxWithMaxWeight(10);
        coffeeBox.add(new Item("Saludo", 5));
        coffeeBox.add(new Item("Pirkka", 5));
        coffeeBox.add(new Item("Kopi Luwak", 5));
        System.out.println(coffeeBox.isInBox(new Item("Saludo")));
        System.out.println(coffeeBox.isInBox(new Item("Pirkka")));
        System.out.println(coffeeBox.isInBox(new Item("Kopi Luwak")));

        OneItemBox tinyBox = new OneItemBox();

        tinyBox.add(new Item("Socks", 5));
        tinyBox.add(new Item("Hat", 5));
        System.out.println(tinyBox.isInBox(new Item("Socks")));
        System.out.println(tinyBox.isInBox(new Item("Hat")));
    }
}
