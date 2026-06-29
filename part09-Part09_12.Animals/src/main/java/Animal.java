public abstract class Animal {
    private String name;

    public Animal(String name) {
        this.name = name;
    }

    protected void eat() {
        System.out.println(this.name + " eats");
    }

    protected void sleep() {
        System.out.println(this.name + " sleeps");
    }

    protected String getName(){
        return this.name;
    }
}
