import java.util.ArrayList;

public class RideHistory {

    private ArrayList<Order> orders;

    public RideHistory() {
        orders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void displayAllOrders() {
        System.out.println("\n===== RIDE HISTORY =====");

        if (orders.isEmpty()) {
            System.out.println("No rides yet.");
            return;
        }

        System.out.println("You have " + orders.size() + " rides in history:");
        for (Order o : orders) {
            o.displayOrderDetails();
        }
    }
}