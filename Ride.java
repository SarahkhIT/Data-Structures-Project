//lena
public abstract class Ride implements IRide {
    // Counter to automatically generate a unique ID for each ride
    private static int counter = 1;
    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private IDateTime pickupTime;
    private IDateTime dropoffTime;
    private IDriver driver;

    // Constructor to initialize a ride with its basic details
    public Ride(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        this.rideId = counter++;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
        this.driver = null; // Driver will be assigned later when scheduling the ride
    }

    // Getters and Setters
    public int getRideId() {
        return rideId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public IDateTime getPickupTime() {
        return pickupTime;
    }

    public void setPickupTime(IDateTime pickupTime) {
        this.pickupTime = pickupTime;
    }

    public IDateTime getDropoffTime() {
        return dropoffTime;
    }

    public void setDropoffTime(IDateTime dropoffTime) {
        this.dropoffTime = dropoffTime;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }
}
