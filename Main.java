import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CarRentalSystem system = new CarRentalSystem();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Car Rental Menu ---");
            System.out.println("1. View Available Cars");
            System.out.println("2. Rent a Car");
            System.out.println("3. Return a Car");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    system.showAvailableCars();
                    break;
                case 2:
                    System.out.print("Enter Car ID: ");
                    String rentId = sc.next();
                    System.out.print("Enter number of rental days: ");
                    int days = sc.nextInt();
                    system.rentCar(rentId, days);
                    break;
                case 3:
                    System.out.print("Enter Car ID to return: ");
                    String returnId = sc.next();
                    system.returnCar(returnId);
                    break;
                case 4:
                    System.out.println("Thank you for using the system!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
    }
}
