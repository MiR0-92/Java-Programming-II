public class Book implements Comparable<Book> {
    private String name;
    private int ageRequired;

    public Book (String name, int ageRequired){
        this.name = name;
        this.ageRequired = ageRequired;
    }

    public String getName(){
        return this.name;
    }

    public int getAge(){
        return this.ageRequired;
    }

    @Override
    public int compareTo(Book book){
        return book.getAge() - this.ageRequired;
    }

    @Override
    public String toString(){
        return this.name + " (recommended for " + this.ageRequired + " year-olds or older)";
    }
}
