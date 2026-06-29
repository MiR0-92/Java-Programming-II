public class List<T> {
    private T[] values;
    private int firstFreeIndex;

    public List(){
        this.values = (T[]) new Object[10];
        this.firstFreeIndex = 0;
    }

    public void add(T value){
        this.values[firstFreeIndex] = value;
        firstFreeIndex++;
        grow();
    }

    public int getIndex(T value){
        for (int i = 0; i < this.firstFreeIndex; i++) {
            if (this.values[i].equals(value)){
                return i;
            }
        }

        return -1;
    }

    public boolean contains(T value){
        return getIndex(value) >= 0;
    }

    private void moveFromLeft(int value){
        for (int index = 0; index < this.firstFreeIndex; index++){
            this.values[index] = this.values[index +1];
        }
    }

    public void remove(T value){
        int indexOfValue = getIndex(value);
        if (indexOfValue < 0){
            return;
        }

        moveFromLeft(indexOfValue);
        firstFreeIndex--;
    }

    public int size(){
        return this.firstFreeIndex;
    }

    public T value(int index){
        if (index < 0 || index >= this.firstFreeIndex){
            throw new ArrayIndexOutOfBoundsException("Index " + index + "[0, " + this.firstFreeIndex);
        }
        return this.values[index];
    }

    private void grow(){
        int newLength = this.values.length + this.values.length/2;
        T[] newList = (T[]) new Object[newLength];

        for (int i = 0; i < this.values.length; i++) {
            newList[i] = this.values[i];
        }
        this.values = newList;
    }

}
