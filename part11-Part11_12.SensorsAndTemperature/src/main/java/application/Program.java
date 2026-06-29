package application;

public class Program {

    public static void main(String[] args) {
        // you can test your classes here:

    AverageSensor helsinkiRegion = new AverageSensor();
    helsinkiRegion.addSensor(new StandardSensor(3));
    helsinkiRegion.addSensor(new StandardSensor(7));

    System.out.println("readings: " + helsinkiRegion.readings());

    }

}
