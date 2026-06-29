
public class Main {

    public static void main(String[] args) {
        
        NoiseCapable dog = new Dog();
        dog.makeNoise();

        NoiseCapable garfield = new Cat("Garfield");
        garfield.makeNoise();
        Cat cat = (Cat) garfield;
        cat.makeNoise();
    }

}
