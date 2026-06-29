import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        // make test programs here
        HashMap<SimpleDate, Integer> test = new HashMap<>();
        SimpleDate newYear = new SimpleDate(31, 12, 2025);
        test.put(new SimpleDate(1, 01, 2011), 200);
        test.put(newYear, 2010);
        test.put(new SimpleDate(1, 01, 2011), 200);

        System.out.println(test.get(newYear));
        System.out.println(test.get(new SimpleDate(1, 01, 2020)));
    }
}