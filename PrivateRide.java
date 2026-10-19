public class PrivateRide extends Ride implements IPrivateRide{
    private IRider rider;

    public PrivateRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime, IRider rider){
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.rider = rider;
    }

    public IRider getRider(){
        return rider;
    }

    public void setRider(IRider rider){
        this.rider = rider;
    }

    @Override
    public boolean hasRider(int riderId){
        return this.rider != null && this.rider.getId() == riderId;
    }

    public String toString(){
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";
        String riderInfo = (getRider() != null) ? (getRider().getId() + "") : "None";
        
        return String.format("Private Ride Information\nID: %d\nPickup: %s (%s)\nDropoff: %s (%s)\nDriver ID: %s\nRider ID: %s\n", 
                             getRideId(), 
                             getPickupLocation(), getPickupTime().format(), 
                             getDropoffLocation(), getDropoffTime().format(), 
                             driverInfo, 
                             riderInfo);
    }
}
