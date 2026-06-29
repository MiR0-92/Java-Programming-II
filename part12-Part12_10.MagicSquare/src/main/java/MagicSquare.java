
import java.util.ArrayList;
import java.util.Collections;

public class MagicSquare {

    private int[][] square;

    // ready constructor
    public MagicSquare(int size) {
        if (size < 2) {
            size = 2;
        }

        this.square = new int[size][size];
        
    }

    // implement these three methods
    public ArrayList<Integer> sumsOfRows() {

        ArrayList<Integer> listofSums = new ArrayList<>();

        for (int row = 0; row < square.length; row++) {
            int sum = 0;
            for (int column = 0; column < square.length; column++) {
                sum += this.square[row][column];
            }
            listofSums.add(sum);

        }

        return listofSums;
    }

    public void print() {
        for (int row = 0; row < square.length; row++) {
            for (int column = 0; column < square[row].length; column++) {
                System.out.print(square[row][column] + " ");
            }
            System.out.println();
        }
    }

    public ArrayList<Integer> sumsOfColumns() {

        ArrayList<Integer> listOfSums = new ArrayList<>();
        for (int row = 0; row < square.length; row++) {
            int sum = 0;

            for (int column = 0; column < square[row].length; column++) {
                sum += this.square[column][row];
            }
            listOfSums.add(sum);
        }

        return listOfSums;
    }

    public ArrayList<Integer> sumsOfDiagonals() {
        int sum = 0;
        int sum1 = 0;
        ArrayList<Integer> listOfSums = new ArrayList<>();

        for (int row = 0; row < square.length; row++) {
            int column = this.square[row].length - 1;
            sum += this.square[row][row];
            sum1 += this.square[row][column - row];
        }
        listOfSums.add(sum);
        listOfSums.add(sum1);
        return listOfSums;
    }

    // ready-made helper methods -- don't touch these
    public boolean isMagicSquare() {
        return sumsAreSame() && allNumbersDifferent();
    }

    public ArrayList<Integer> giveAllNumbers() {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int row = 0; row < square.length; row++) {
            for (int col = 0; col < square[row].length; col++) {
                numbers.add(square[row][col]);
            }
        }

        return numbers;
    }

    public boolean allNumbersDifferent() {
        ArrayList<Integer> numbers = giveAllNumbers();

        Collections.sort(numbers);
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i - 1) == numbers.get(i)) {
                return false;
            }
        }

        return true;
    }

    public boolean sumsAreSame() {
        ArrayList<Integer> sums = new ArrayList<>();
        sums.addAll(sumsOfRows());
        sums.addAll(sumsOfColumns());
        sums.addAll(sumsOfDiagonals());

        if (sums.size() < 3) {
            return false;
        }

        for (int i = 1; i < sums.size(); i++) {
            if (sums.get(i - 1) != sums.get(i)) {
                return false;
            }
        }

        return true;
    }

    public int readValue(int x, int y) {
        if (x < 0 || y < 0 || x >= getWidth() || y >= getHeight()) {
            return -1;
        }

        return this.square[y][x];
    }

    public void placeValue(int x, int y, int value) {
        if (x < 0 || y < 0 || x >= getWidth() || y >= getHeight()) {
            return;
        }

        this.square[y][x] = value;
    }

    public int getWidth() {
        return this.square.length;
    }

    public int getHeight() {
        return this.square.length;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        for (int row = 0; row < square.length; row++) {
            for (int col = 0; col < square[row].length; col++) {
                result.append(square[row][col]).append("\t");
            }

            result.append("\n");
        }

        return result.toString();
    }
}
