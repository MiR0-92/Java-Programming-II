
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();
        while (true) {
            System.out.print("Input the name of the book, empty stops: ");
            String inputBook = scanner.nextLine();
            if (inputBook.isEmpty()) {
                break;
            }
            System.out.print("Input age recommendation: ");
            int inputAge = Integer.valueOf(scanner.nextLine());
            books.add(new Book(inputBook, inputAge));
            System.out.println();
        }
        System.out.println(books);
        System.out.println();

        Comparator<Book> compare = Comparator.comparing(Book::getAge).thenComparing(Book::getName);
        Collections.sort(books, compare);
        books.stream().forEach(book -> System.out.println(book));
    }
}
