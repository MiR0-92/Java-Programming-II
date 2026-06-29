package validating;

public class Person {

    private String name;
    private int age;

    public Person(String name, int age) {
        if (name == null || (name.isEmpty() || name.length() > 40) || (age < 0 || age > 120)){
            throw new IllegalArgumentException("The age should be between 0 and 120, and the person's name can't be empty, null or over 40 characters!");
        }
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
