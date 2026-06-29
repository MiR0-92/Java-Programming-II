
import java.util.ArrayList;
import java.util.Collections;

public class MainProgram {

    public static void main(String[] args) {
        ArrayList<Human> humans = new ArrayList<>();
        Human first = new Human("Aku", 0);
        Human second = new Human("Roope", 2147483647);

        /*
         * Uncomment the comment below when you have completed the compareTo-method.
         */
        System.out.println(first.compareTo(second));
    }
}
