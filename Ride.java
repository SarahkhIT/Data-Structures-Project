public abstract class Ride implements IRide, Comparable<IRide> {
    

    
    private final int rideId;
    private final String pickupLocation;
    private final String dropoffLocation;
    private final ITimeSlot timeSlot;
    private final IDriver driver;

    // constructor to initialize ride details 
    public Ride(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        this.rideId = rideId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.timeSlot = timeSlot;
        this.driver = driver;
    }

    public int getRideId() {
        return rideId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    

    public String getDropoffLocation() {
        return dropoffLocation;
    }


    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }


    public IDriver getDriver() {
        return driver;
    }


    // to check if rider exists
    public abstract boolean hasRider(int riderId);

    public int compareTo(IRide other) {
        if (this.rideId < other.getRideId())
            return -1;
        else if (this.rideId > other.getRideId())
            return 1;
        else
            return 0;
    }

    public String toString() {
        String driverName = (driver != null) ? driver.getName() : "No Driver";
        return "Ride ID: " + rideId + ", Pickup: " + pickupLocation + ", Dropoff: " + dropoffLocation + ", Driver: " + driverName;
    }
}
