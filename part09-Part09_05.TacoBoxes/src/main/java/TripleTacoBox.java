public class TripleTacoBox implements TacoBox {
    private int tacos;

    public TripleTacoBox(){
        this.tacos = 3;
    }

    public int tacosRemaining(){
        return this.tacos;
    }

    public void eat(){

        if (this.tacos == 0){
            return;
        }
        this.tacos -= 1;
    }
    @Override
    public String toString(){
        return "Tacos Remaining: " + this.tacos;
    }
}
