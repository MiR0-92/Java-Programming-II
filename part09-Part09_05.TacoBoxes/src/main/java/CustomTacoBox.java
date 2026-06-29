public class CustomTacoBox implements TacoBox{
    private int tacosNumber;

    public CustomTacoBox(int number){
        this.tacosNumber = number;
    }

    public void eat(){
        if (tacosNumber == 0){
            return;
        }
        this.tacosNumber -= 1;
    }

    public int tacosRemaining(){
        return this.tacosNumber;
    }
}
