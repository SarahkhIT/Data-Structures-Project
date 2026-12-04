public abstract class Ride implements IRide, Comparable<IRide> {
    
    private static int counter = 1;
    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private IDateTime pickupTime;
    private IDateTime dropoffTime;
    private IDriver driver;

    // constructor to initialize ride attributes and generate unique id
    public Ride(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        this.rideId = counter++;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.pickupTime = pickupTime;
        this.dropoffTime = dropoffTime;
        this.driver = null;
    }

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

    // abstract method to check if a rider participates in this ride
    public abstract boolean hasRider(int riderId);

    // compare rides alphabetically by pickup location, then by id
    public int compareTo(IRide other) {
        int result = this.pickupLocation.compareTo(other.getPickupLocation());
        if (result != 0) {
            return result;
        }
        
        if (this.rideId < other.getRideId()) {
            return -1;
        } else if (this.rideId > other.getRideId()) {
            return 1;
        } else {
            return 0;
        }
    }

    public String toString() {
        String driverName = (driver != null) ? driver.getName() : "No Driver";
        return "Ride ID: " + rideId + ", Pickup: " + pickupLocation + ", Dropoff: " + dropoffLocation + ", Driver: " + driverName;
    }
}
