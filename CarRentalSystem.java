import java.util.*;

public class CarRentalSystem {
    private List<Car> cars;

    public CarRentalSystem() {
        cars = new ArrayList<>();
        // Adding base + inherited cars
        cars.add(new Car("C1", "Maruti Swift", 500));
        cars.add(new LuxuryCar("L1", "BMW 5 Series", 2500));
        cars.add(new ElectricCar("E1", "Tata Nexon EV", 800));
    }

    public void showAvailableCars() {
        System.out.println("\nAvailable Cars:");
        for (Car car : cars) {
            if (car.isAvailable()) {
                System.out.println(car.getDetails());
            }
        }
    }

    public void rentCar(String id, int days) {
        for (Car car : cars) {
            if (car.id.equalsIgnoreCase(id) && car.isAvailable()) {
                car.rent();
                double total = car.calculatePrice(days);
                System.out.println("Car rented! Total Price: ₹" + total);
                return;
            }
        }
        System.out.println("Car not available or invalid ID.");
    }

    public void returnCar(String id) {
        for (Car car : cars) {
            if (car.id.equalsIgnoreCase(id) && !car.isAvailable()) {
                car.returnCar();
                System.out.println("Car returned successfully.");
                return;
            }
        }
        System.out.println("Invalid ID or car was not rented.");
    }
}
