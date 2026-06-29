package application;

public class StandardSensor implements Sensor {
    private int number;

    public StandardSensor(int number){
        this.number = number;
    }
    @Override
    public boolean isOn(){
        return true;
    }

    public void setOn(){

    }

    public void setOff(){

    }
    @Override
    public int read(){
        if (!isOn()){
            throw new IllegalStateException("The sensor is Off!");
        }
        return this.number;
    }
}
