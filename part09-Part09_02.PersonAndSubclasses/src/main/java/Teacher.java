public class Teacher extends Person {
    private int salary;

    public Teacher(String name, String address, int salary){
        super.setName(name);
        super.setAddress(address);
        this.salary = salary;
    }

    @Override
    public String toString(){
        return super.toString() + "\n  salary " + this.salary + " euro/month";
    }
}
