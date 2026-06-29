import java.util.ArrayList;

public class BookCount extends ArrayList<Integer> {
    private ArrayList<Book> books;

    public BookCount(){
        this.books = new ArrayList<>();
    }

    public void add(Book book){
        this.books.add(book);
    }

    @Override
    public String toString(){
        return books.size() + " books in total";
    }
}
