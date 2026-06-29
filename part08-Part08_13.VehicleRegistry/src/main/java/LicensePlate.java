
import java.util.Objects;

public class LicensePlate {
    // don't modify existing parts of this class

    // these instance variables have been defined as final, meaning 
    // that once set, their value can't be changed
    private final String liNumber;
    private final String country;

    public LicensePlate(String country, String liNumber) {
        this.liNumber = liNumber;
        this.country = country;
    }

    @Override
    public String toString() {
        return country + " " + liNumber;
    }

    @Override
    public boolean equals(Object obj){

        if (this == obj){
            return true;
        }
        if (obj == null){
            return false;
        }

        if (this.getClass() != obj.getClass()){
            return false;
        }

        LicensePlate convertObj = (LicensePlate) obj;

        if (this.liNumber.equals(convertObj.liNumber) && this.country.equals(convertObj.country)){
            return true;
        }

        return false;
    }

    @Override
    public int hashCode(){
        if (this.liNumber == null){
            return this.country.hashCode();
        }

        return this.liNumber.hashCode() + this.country.hashCode();
    }
}
