public class Organism implements Movable{
    private int xCoordinates;
    private int yCoordinates;

    public Organism(int x,int y){
        this.xCoordinates = x;
        this.yCoordinates = y;
    }
    @Override
    public void move(int dx, int dy){
        this.xCoordinates += dx;
        this.yCoordinates += dy;
    }
    @Override
    public String toString(){
        return "x: " + this.xCoordinates + "; y: " + yCoordinates;
    }
}
