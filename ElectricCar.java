public class ElectricCar extends Car {
    private double chargingFeePerDay = 50;

    public ElectricCar(String id, String brand, double pricePerDay) {
        super(id, brand, pricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        return super.calculatePrice(days) + (chargingFeePerDay * days);
    }

    @Override
    public String getDetails() {
        return "[Electric] " + super.getDetails();
    }
}
