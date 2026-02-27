import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        
        RideHistory rideHistory = new RideHistory();
        ArrayList<Driver> drivers = new ArrayList<>();

        // Create Vehicles
        Vehicle car = new Car("Car 1");
        Vehicle bike = new Bike("Bike 1");
        Vehicle shuttle = new Shuttle("Shuttle 1");

        // Create Drivers
        drivers.add(new Driver("D1", "Ahmed", 4.8, car));
        drivers.add(new Driver("D2", "Mohamed", 4.5, bike));
        drivers.add(new Driver("D3", "Ahmad", 4.2, shuttle));

        System.out.println("===== Welcome to Uber System =====");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your phone: ");
        String phone = scanner.nextLine();

        User user = new User("User 1", name, phone);

        while (true) {
            System.out.println("\n1. Request Ride");
            System.out.println("2. View Ride History");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number (1, 2, or 3).");
                continue;
            }

            if (choice == 1) {
                System.out.println("\n--- Request a Ride ---");
                System.out.println("1. Car  2. Bike 3. Shuttle");
                System.out.print("Choose Vehicle Type: ");
                
                int vehicleChoice;
                try {
                    vehicleChoice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Returning to menu.");
                    continue;
                }

                System.out.print("Enter distance (km): ");
                double distance;
                try {
                    distance = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid distance. Returning to menu.");
                    continue;
                }

                System.out.print("Enter multiplier (1.0 normal, 1.5 rush hour (from 2:30 to 5:30 )): ");
                double multiplier = 1.0;
                try {
                    multiplier = Double.parseDouble(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid multiplier. Using 1.0 default.");
                }

                System.out.print("Enter promo code (or NONE): ");
                String promo = scanner.nextLine();

                
                Driver assignedDriver = null;
                for (Driver d : drivers) {
                    if (d.isAvailable()) {
                        if (vehicleChoice == 1 && d.getVehicle() instanceof Car) assignedDriver = d;
                        else if (vehicleChoice == 2 && d.getVehicle() instanceof Bike) assignedDriver = d;
                        else if (vehicleChoice == 3 && d.getVehicle() instanceof Shuttle) assignedDriver = d;
                        
                        if (assignedDriver != null) break;
                    }
                }

                if (assignedDriver == null) {
                    System.out.println("No available drivers for this type right now.");
                    continue;
                }

                
                Order order = new Order(user, assignedDriver, distance, multiplier, promo);
                order.startRide();
                order.completeRide();
                
                rideHistory.addOrder(order);
                
                order.displayOrderDetails();

                System.out.print("Rate your driver (1-5): ");
                try {
                    double rating = Double.parseDouble(scanner.nextLine());
                    assignedDriver.updateRating(rating);
                    if (rating == 4 || rating == 5) System.out.println("We're glad you had a great trip! Have a nice day");
                    else if (rating == 1 || rating == 2) System.out.println("We apologize. We will consider and review this driver.");
                } catch (NumberFormatException e) {
                    System.out.println("Rating skipped.");
                }

            } else if (choice == 2) {
                
                rideHistory.displayAllOrders();

            } else if (choice == 3) {
                System.out.println("Thank you for using Uber. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Try again.");
            }
        }
        scanner.close();
    }
}