public class Car {
    protected String id;
    protected String brand;
    protected double pricePerDay;
    protected boolean isRented;

    public Car(String id, String brand, double pricePerDay) {
        this.id = id;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
        this.isRented = false;
    }

    public double calculatePrice(int days) {
        return pricePerDay * days;
    }

    public void rent() {
        isRented = true;
    }

    public void returnCar() {
        isRented = false;
    }

    public boolean isAvailable() {
        return !isRented;
    }

    public String getDetails() {
        return id + " - " + brand + " - ₹" + pricePerDay + "/day";
    }
}
