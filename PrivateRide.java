public class PrivateRide extends Ride implements IPrivateRide {
    private IRider rider;

    // Constructor for PrivateRide class that initializes the ride's attributes and
    // the associated rider
    public PrivateRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime,
            IRider rider) {
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.rider = rider;
    }

    // Returns the rider associated with this private ride
    public IRider getRider() {
        return rider;
    }

    // Sets the rider associated with this private ride
    public void setRider(IRider rider) {
        this.rider = rider;
    }

    // Checks whether the specified rider participates in this private ride by
    // comparing rider IDs
    public boolean hasRider(int riderId) {
        return this.rider != null && this.rider.getId() == riderId;
    }

    // Returns a formatted string describing the private ride, including ride ID,
    // pickup and dropoff locations and times, driver ID, and rider ID
    public String toString() {
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";
        String riderInfo = (getRider() != null) ? (getRider().getId() + "") : "None";

        return String.format(
                "Private Ride Information\nID: %d\nPickup: %s (%s)\nDropoff: %s (%s)\nDriver ID: %s\nRider ID: %s\n",
                getRideId(),
                getPickupLocation(), getPickupTime().format(),
                getDropoffLocation(), getDropoffTime().format(),
                driverInfo, riderInfo);
    }
}
