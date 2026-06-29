import java.util.ArrayList;

public class MainProgram {

    public static void main(String[] args) {
    Employees university = new Employees();
    ArrayList<Person> persons = new ArrayList<>();
    persons.add(new Person("Petrus", Education.PHD));
    persons.add(new Person("Arto", Education.HS));
    persons.add(new Person("Elina", Education.PHD));

    university.add(persons);

    university.print(Education.PHD);

    }
}
