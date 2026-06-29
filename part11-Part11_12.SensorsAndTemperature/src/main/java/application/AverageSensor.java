package application;
import java.util.ArrayList;
import java.util.List;

public class AverageSensor implements Sensor {
    private ArrayList<Sensor> sensors;
    private ArrayList<Integer> readings;

    public AverageSensor() {
        this.sensors = new ArrayList<>();

        this.readings = new ArrayList<>();
    }

    @Override
    public boolean isOn() {
        boolean averageSensorState = false;

        for (Sensor sensor : sensors) {
            if (sensor.isOn()){
                averageSensorState = true;
            }
        }
        return averageSensorState;
    }

    @Override
    public void setOn() {
        this.sensors.forEach(sensor -> sensor.setOn());
    }

    @Override
    public void setOff() {
        this.sensors.forEach(sensor -> sensor.setOff());
    }

    public void addSensor(Sensor toAdd) {
        this.sensors.add(toAdd);
    }

    @Override
    public int read() {
        if (this.sensors.isEmpty()) {
            throw new IllegalStateException("The Average Sensor is Off or no sensors found!");
        }

        double average = this.sensors.stream().mapToInt(sensor -> sensor.read()).average().getAsDouble();
        this.readings.add((int) average);
        return (int) average;

    }

    public List<Integer> readings() {
        return readings;
    }

}
