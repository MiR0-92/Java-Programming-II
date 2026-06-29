import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        // write your test code here
        ArrayList<Person> persons = new ArrayList<>();
        Teacher ada = new Teacher("Ada Lovelace", "24 Maddox St. London W1S 2QN", 1200);
        Teacher esko = new Teacher("Esko Ukkonen", "Mannerheimintie 15 00100 Helsinki", 5400);
        Student ollie = new Student("Ollie", "6381 Hollywood Blvd. Los Angeles 90028");
        persons.add(ada);
        persons.add(ollie);
        persons.add(esko);

        
        for (int i = 0; i < 25; i++) {
            ollie.study();
        }
        printPersons(persons);
    }

    public static void printPersons(ArrayList<Person> persons){
        for (Person person : persons) {
            System.out.println(person);
        }
    }

}
