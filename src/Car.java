public class Car {
    private String model;
    private int year;
    private boolean isElectric;

    public Car(String model,int year,boolean isElectric){
        this.model=model;
        this.year=year;
        this.isElectric=isElectric;
    }

    public String getModel(){return model;}
    public int getYear(){return year;}
    public boolean isElectric(){return isElectric;}
    @Override
    public String toString() {
        return model + " (Year: " + year + ", Electric: " + isElectric + ")";
    }
}
