public class LuxuryCar extends Car {
    private double luxuryTaxRate = 0.2;

    public LuxuryCar(String id, String brand, double pricePerDay) {
        super(id, brand, pricePerDay);
    }

    @Override
    public double calculatePrice(int days) {
        double base = super.calculatePrice(days);
        return base + (base * luxuryTaxRate);
    }

    @Override
    public String getDetails() {
        return "[Luxury] " + super.getDetails();
    }
}
