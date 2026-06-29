
import java.util.ArrayList;
import java.util.Scanner;

public class AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int total = 0;
        while (true) {
            int input = Integer.valueOf(scanner.nextLine());
            
            if (input < 0){
                continue;
            }
            else if (input == 0){
                Double average = 1.0 * total/numbers.size();
                if (average.isNaN()){
                    System.out.println("Cannot calculate the average");
                    break;
                } else{
                    System.out.println(average);
                    break;
                }
            }
            numbers.add(input);
            total += input;
        
        }
    }
}
