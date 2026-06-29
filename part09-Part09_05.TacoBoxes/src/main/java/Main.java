
public class Main {

    public static void main(String[] args) {
        // Test your code here!
        CustomTacoBox tacoBox = new CustomTacoBox(10);
        
        System.out.println(tacoBox.tacosRemaining());
        tacoBox.eat();
        System.out.println(tacoBox.tacosRemaining());
        tacoBox.eat();
        System.out.println(tacoBox.tacosRemaining());
        tacoBox.eat();
        System.out.println(tacoBox.tacosRemaining());
        tacoBox.eat();
        System.out.println(tacoBox.tacosRemaining());
    }
}
