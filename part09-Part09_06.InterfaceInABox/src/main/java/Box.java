import java.util.ArrayList;

public class Box implements Packable {
    private double maximumCapacity;
    private ArrayList<Packable> box;

    public Box(double maximumCapacity){
        this.maximumCapacity = maximumCapacity;
        this.box = new ArrayList<>();
    }

    public void add(Packable packable){

        if(packable.weight() <= this.maximumCapacity){
            this.box.add(packable);
            this.maximumCapacity -= packable.weight();
        } else {
            return;
        }
    }

    public double weight(){
        double totalWeight = 0.0;

        for (Packable item : this.box) {
            totalWeight += item.weight();
        }
        return totalWeight;
    }

    public String toString(){
        return "Box: " + this.box.size() + " items, total weight " + weight() + " kg";
    }
}
