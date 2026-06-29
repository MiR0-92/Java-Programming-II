
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Container first = new Container();
        Container second = new Container();

        while (true) {
            System.out.println("First: " + first);
            System.out.println("Second: " + second);
            System.out.print("> ");
            String input = scan.nextLine();

            String[] inputSplit = input.split(" ");
            String text = inputSplit[0];
            int number = Integer.valueOf(inputSplit[1]);

            if (text.equals("add")) {
                first.add(number);
            } else if (text.equals("remove")) {
                second.remove(number);
            } else if (text.equals("move")) {

                if (number > first.contains() && first.contains() > 0) {
                    second.add(first.contains());
                    first.remove(number);
                } else{
                    continue;
                }
                second.add(first.contains());
                first.remove(number);
            }

        }
    }

}
