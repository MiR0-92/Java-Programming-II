package application;

import java.util.Random;

public class TemperatureSensor implements Sensor {
    private boolean sensorState;
    public TemperatureSensor(){
        this.sensorState = false;
    }
    public boolean isOn(){
        return this.sensorState;
    }
    @Override
    public void setOn(){
        sensorState = true;
    }
    @Override
    public void setOff(){
        this.sensorState = false;
    }

    public int read(){

        setOn();
        int min = -30, max = 30;
        Random rand = new Random();
        int temperature = rand.nextInt(max-min + 1) + min;
        if (this.sensorState == false){
            throw new IllegalStateException("The sensor is OFF!");
        }
        return temperature;

    }
}
