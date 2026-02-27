public class Order {

    private static int counter = 1;

    private final int orderId;
    private User user;
    private Driver driver;
    private double distance;
    private double totalFare;
    private String status; 

    public Order(User user, Driver driver, double distance, double surgeMultiplier, String promoCode) {
        this.orderId = counter++;
        this.user = user;
        this.driver = driver;
        this.distance = distance;

        double baseFare = driver.getVehicle().calculateFare(distance);
        baseFare *= surgeMultiplier;

        double discount = applyPromoCode(baseFare, promoCode);

        this.totalFare = baseFare - discount;
        this.status = "Created"; 
    }

    private double applyPromoCode(double fare, String promoCode) {
        if (promoCode.equalsIgnoreCase("SAVE10")) {
            return fare * 0.10;
        } else if (promoCode.equalsIgnoreCase("SAVE20")) {
            return fare * 0.20;
        } else if (promoCode.equalsIgnoreCase("NONE")) {
            return 0;
        }
        return 0;
    }

    public void startRide() {
        this.status = "In Progress";
    }

    public void completeRide() {
        this.status = "Completed";
    }

    public void displayOrderDetails() {
        System.out.println("\n===== ORDER SUMMARY =====");
        System.out.println("Order ID: " + orderId);
        System.out.println("User: " + user.getName());
        System.out.println("Driver: " + driver.getName());
        System.out.println("Vehicle ID: " + driver.getVehicle().getVehicleId());
        System.out.println("Distance: " + distance + " km");
        System.out.println("Total Fare: $" + totalFare);
        System.out.println("Status: " + status);
        System.out.println("=========================");
    }
}