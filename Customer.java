public class Customer extends User {
    public Customer(String name, String email) {
        super(name, email);
    }

    @Override
    public void showDetails() {
        System.out.println("Customer Name: " + getName());
        System.out.println("Email: " + getEmail());
    }
}
