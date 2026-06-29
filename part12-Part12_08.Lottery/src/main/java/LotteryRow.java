
import java.util.ArrayList;
import java.util.Random;

public class LotteryRow {

    private ArrayList<Integer> numbers;

    public LotteryRow() {
        // Draw the numbers when the LotteryRow is created
        this.randomizeNumbers();
    }

    public ArrayList<Integer> numbers() {
        return this.numbers;
    }

    public void randomizeNumbers() {

        this.numbers = new ArrayList<>();

        Random number = new Random();

        for (int i = 0; i < 7; i++) {
            
            int oneToForthy = number.nextInt(40) + 1;
            if (containsNumber(oneToForthy)) {
                i-=1;
                continue;
            }
            this.numbers.add(oneToForthy);

        }
    }

    public boolean containsNumber(int number) {
        // Check here whether the number is among the drawn numbers

        return this.numbers.contains(number);
    }
}
