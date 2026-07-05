public class Car {
    private String ID;
    private String model;
    private String brand;
    private double basePricePerDay;
    private boolean isAvailable;

    public Car(String ID, String model, String brand, double basePricePerDay) {
        this.ID = ID;
        this.model = model;
        this.brand = brand;
        this.basePricePerDay = basePricePerDay;
        this.isAvailable = true;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getBasePricePerDay() {
        return basePricePerDay;
    }

    public void setBasePricePerDay(double basePricePerDay) {
        this.basePricePerDay = basePricePerDay;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void rent(){
        this.isAvailable = false;
    }

    public void returnCar(){
        this.isAvailable = true;
    }

    public double calculatePrice(int rentalDays){
        return this.basePricePerDay * rentalDays;
    }


}
