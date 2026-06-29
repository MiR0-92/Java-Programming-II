
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Write your program here
        ArrayList<String> listOfInputs = new ArrayList<>();
        System.out.println("Input numbers, type \"end\" to stop");
        while (true) {
            String input = scanner.nextLine();

            if (input.equals("end")){
                break;
            }

            listOfInputs.add(input);
        }

        double average = listOfInputs.stream().mapToInt(strings -> Integer.valueOf(strings)).average().getAsDouble();
        System.out.println("average of the numbers: " + average);
    }
}
