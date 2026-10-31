public abstract class Ride implements IRide {

    // Static counter to generate unique internal ride IDs automatically
    private static int idCounter = 1;

    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private final IDateTime pickupTime;
    private final IDateTime dropoffTime;
    private IDriver driver;

    // Constructor for Ride class that initializes the ride's attributes and assigns
    // a unique ride ID
    public Ride(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        // Assign the current value of the counter and then increment it
        this.rideId = idCounter++;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
    }

    // Setters and getters for the ride's attributes, including pickup and dropoff
    // locations, pickup and dropoff times, and the assigned driver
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

    public IDateTime getDropoffTime() {
        return dropoffTime;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }

    // compares rides alphabetically by pickup location
    @Override
    public int compareTo(IRide other) {
        return this.pickupLocation.compareTo(other.getPickupLocation());
    }

    // Abstract method to check whether a rider participates in this ride, to be
    // implemented by subclasses
    @Override
    public abstract boolean hasRider(int riderId);
}