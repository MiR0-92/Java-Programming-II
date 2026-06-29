
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int first = 0;
        int second = 0;

        while (true) {
            System.out.println("First: " + first + "/100");
            System.out.println("Second: " + second + "/100");
            System.out.print("> ");

            String input = scan.nextLine();
            String[] spitInput = input.split(" ");
            int number = Integer.valueOf(spitInput[1]);

            if (input.equals("quit")) {
                break;
            } else if (spitInput[0].equals("add")) {

                if (number < 0) {
                    continue;
                }
                first += number;
                if (first > 100) {
                    first = 100;
                }

            } else if (spitInput[0].equals("move")) {

                if (number > first) {
                    second += first;
                    first = 0;
                } else {
                    first -= number;
                    second += number;
                }

                if (second > 100) {
                    second = 100;
                }
            } else if (spitInput[0].equals("remove")) {
                if (number < 0) {
                    continue;
                }
                second -= number;
                if (second < 0) {
                    second = 0;
                }
            }

        }
    }
}
