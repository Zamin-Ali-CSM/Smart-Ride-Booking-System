
public class Rider extends User {

    private static int nextRiderId = 101;

    public Rider(String name, String phone) {

        super(nextRiderId++, name, phone);

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Rider name cannot be empty!"
            );
        }

        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Phone number cannot be empty!"
            );
        }
    }

    public void bookRide() {
        System.out.println(name + " is booking a ride...");
    }

    @Override
    public void displayDetails() {
        System.out.println("Rider ID: " + userId);
        System.out.println("Rider Name: " + name);
        System.out.println("Phone: " + phone);
    }
}


