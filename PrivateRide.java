public class PrivateRide extends Ride implements IPrivateRide {
    
    private IRider rider;

    // private ride details
    public PrivateRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime, IRider rider) {
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.rider = rider;
    }

    public IRider getRider() {
        return rider;
    }

    public void setRider(IRider rider) {
        this.rider = rider;
    }

    // check if this private ride belongs to the given rider id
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
