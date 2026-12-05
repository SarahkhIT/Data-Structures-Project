public class PrivateRide extends Ride implements IPrivateRide {
    
    // private ride has only one rider
    private IRider rider;

    public PrivateRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IRider rider) {
        super(pickupLocation, dropoffLocation, timeSlot);
        this.rider = rider;
    }

    public IRider getRider() {
        return rider;
    }

    public void setRider(IRider rider) {
        this.rider = rider;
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
