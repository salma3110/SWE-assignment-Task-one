public abstract class Vehicle {

    private String vehicleId;
    private double fare;
    private double pricePerKm;

    public Vehicle(String vehicleId, double baseFare, double pricePerKm) {
        this.vehicleId = vehicleId;
        this.fare = baseFare;
        this.pricePerKm = pricePerKm;
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public double getFare() {
        return fare;
    }

    public double getPricePerKm() {
        return pricePerKm;
    }

    public abstract double calculateFare(double distance);
}