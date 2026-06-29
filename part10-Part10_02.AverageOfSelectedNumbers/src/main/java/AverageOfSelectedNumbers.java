
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AverageOfSelectedNumbers {

    public static void main(String[] args) {
        List<String> listOfInputs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input numbers type \"end\" to stop.");

        while (true) {
            String input = scanner.nextLine();
            if (input.equals("end")) {
                break;
            }
            listOfInputs.add(input);
        }

        System.out.println("Print the average of the negative numbers or the positive numbers? (n/p)");
        String positiveOrNegative = scanner.nextLine();

        switch (positiveOrNegative) {
            case "p":
                double positiveAverage = listOfInputs.stream().mapToInt(string -> Integer.parseInt(string))
                        .filter(numbers -> numbers > 0).average().getAsDouble();
                System.out.println("Average of the positive numbers: " + positiveAverage);
                break;
            case "n":
                double negativeAverage = listOfInputs.stream().mapToInt(string -> Integer.parseInt(string))
                        .filter(numbers -> numbers < 0).average().getAsDouble();
                System.out.println("Average of the negative numbers: " + negativeAverage);

                break;

            default:
                System.out.println("Not a number!");
                break;
        }
    }
}
