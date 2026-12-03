//lena
public class PrivateRide extends Ride implements IPrivateRide {
    private IRider rider; // A private ride has only one specific rider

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
}