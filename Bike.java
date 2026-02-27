public class Bike extends Vehicle {

    public Bike(String vehicleId) {
        super(vehicleId, 3.0, 2.0);  
    }

    @Override
    public double calculateFare(double distance) {
        return getFare() + (distance * getPricePerKm());
    }
}