public class Car extends Vehicle {

    public Car(String vehicleId) {
        super(vehicleId, 10.0, 5.0);
    }

    @Override
    public double calculateFare(double distance) {
        return getFare() + (distance * getPricePerKm());
    }
}
