public class PrivateRide implements IPrivateRide {
    
    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private ITimeSlot timeSlot;
    private IRider rider;
    private IDriver driver;

    // constructor to save ride info
    public PrivateRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider, IDriver driver) {
        this.rideId = rideId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.timeSlot = timeSlot;
        this.rider = rider;
        this.driver = driver;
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

    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }

    public IDateTime getPickupTime() {
        if (timeSlot != null) {
            return timeSlot.getStartTime();
        }
        return null;
    }

    public IDateTime getDropoffTime() {
        if (timeSlot != null) {
            return timeSlot.getEndTime();
        }
        return null;
    }

    public IRider getRider() {
        return rider;
    }

    public void setRider(IRider rider) {
        this.rider = rider;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }

    // check if this ride belongs to the given rider id
    public boolean hasRider(int riderId) {
        if (this.rider != null) {
            if (this.rider.getId() == riderId) {
                return true;
            }
        }
        return false;
    }

    // compare rides to sort them alphabetically by pickup location, then by id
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

    // return string of the private ride
    public String toString() {
        String driverName = "No Driver";
        if (driver != null) {
            driverName = driver.getName();
        }
        return "PrivateRide ID: " + rideId + ", Pickup: " + pickupLocation + ", Driver: " + driverName;
    }
}
