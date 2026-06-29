
import java.util.ArrayList;
import java.util.Scanner;

public class PrintingUserInput {

    public static void main(String[] args) {
        ArrayList<String> listOfInputs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine();
            if (input.isEmpty()){
                break;
            }
            listOfInputs.add(input);
        }
        listOfInputs.stream().forEach(value -> System.out.println(value));
    }
}
