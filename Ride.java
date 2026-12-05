public abstract class Ride implements IRide, Comparable<IRide> {
    
    // counter to generate unique ride IDs starting from 1
    private static int counter = 1;
    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private ITimeSlot timeSlot;
    private IDriver driver;

    // constructor to initialize ride details 
    public Ride(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot) {
        this.rideId = counter++;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.timeSlot = timeSlot;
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

    // return start time from the timeSlot 
    public IDateTime getPickupTime() {
        if (timeSlot != null) {
            return timeSlot.getStart();
        }
        return null;
    }

    // update start time by creating a new timeSlot
    public void setPickupTime(IDateTime pickupTime) {
        if (this.timeSlot != null) {
            this.timeSlot = new TimeSlot(pickupTime, this.timeSlot.getEnd());
        }
    }

    // return end time from the timeSlot 
    public IDateTime getDropoffTime() {
        if (timeSlot != null) {
            return timeSlot.getEnd();
        }
        return null;
    }

    // update end time by creating a new timeSlot
    public void setDropoffTime(IDateTime dropoffTime) {
        if (this.timeSlot != null) {
            this.timeSlot = new TimeSlot(this.timeSlot.getStart(), dropoffTime);
        }
    }

    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(ITimeSlot timeSlot) {
        this.timeSlot = timeSlot;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }

    // to check if rider exists
    public abstract boolean hasRider(int riderId);

    // compare rides alphabetically by pickup location, break ties using ride ID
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
