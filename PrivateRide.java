public class PrivateRide extends Ride implements IPrivateRide {
    
    // private ride has only one rider 
    private final IRider rider;

    public PrivateRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        this.rider = rider;
    }

    public IRider getRider() {
        return rider;
    }


    // check if the given rider ID matches the rider in this private ride
    public boolean hasRider(int riderId) {
        if (this.rider != null) {
            return this.rider.getId() == riderId;
        }
        return false;
    }

    public String toString() {
        String riderName = (rider != null) ? rider.getName() : "No Rider";
        String driverName = (getDriver() != null) ? getDriver().getName() : "No Driver";
        return "PrivateRide ID: " + getRideId() + ", Pickup: " + getPickupLocation() + ", Rider: " + riderName + ", Driver: " + driverName;
    }
}
