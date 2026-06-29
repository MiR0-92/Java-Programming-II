public class Person {
    private String name;
    private String address;

    public Person (){
        this.name = null;
        this.address = null;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAddress(String address){
        this.address = address;
    }
    public String toString(){

        return this.name + "\n  " + this.address;
    }
}
