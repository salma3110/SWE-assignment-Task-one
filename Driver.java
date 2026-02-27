public class Driver {

    private final String driverId;
    private final String name;
    private double rating;
    private final Vehicle vehicle;
    private boolean isAvailable;

    public Driver(String driverId, String name, double rating, Vehicle vehicle) {
        this.driverId = driverId;
        this.name = name;
        this.rating = rating;
        this.vehicle = vehicle;
        this.isAvailable = true; 
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailability(boolean availability) {
        this.isAvailable = availability;
    }

    public void updateRating(double newRating) {
        this.rating = (this.rating + newRating) / 2;
    }
}