public class Literacy implements Comparable<Literacy> {
    private String country;
    private int year;
    private String gender;
    private String literacyRate;

    public Literacy(String country, int year, String gender, String literacyRate) {
        this.country = country;
        this.year = year;
        this.gender = gender;
        this.literacyRate = literacyRate;
    }

    public String getCountry() {
        return this.country;
    }

    public int year() {
        return this.year;
    }

    public String getGender() {
        return this.gender;
    }

    public String getRate() {
        return this.literacyRate;
    }

    @Override
    public String toString() {
        return this.country + " (" + this.year + ")," + this.gender + ", " + this.literacyRate;
    }

    @Override
    public int compareTo(Literacy literacy) {
        return this.literacyRate.compareTo(literacy.getRate());
    }
}
