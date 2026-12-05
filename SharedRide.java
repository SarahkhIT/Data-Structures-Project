public class SharedRide extends Ride implements ISharedRide {

    
    private final IBST<Integer,IRider> participants;

    public SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, IDriver driver) {
        super(rideId, pickupLocation, dropoffLocation, timeSlot, driver);
        this.participants = new BST<Integer, IRider>();
    }

    public LinkedList<IRider> getParticipants() {
        return participants.inOrder();
    }

    public boolean addParticipant(IRider rider) 
    {
    if (rider == null)
        return false;
    return participants.insert(rider.getId(), rider);
    }
        
    public boolean removeParticipantById(int riderId) {
    return participants.removeKey(riderId);
    }

    public boolean isEmpty() {
        return participants.empty();
    }

    public boolean hasRider(int riderId) {
        return participants.findKey(riderId);
    }

    public String toString() {
        
        return "SharedRide ID: " + getRideId() + ", Pickup: " + getPickupLocation() + ", Participants Count: " + participants.size();
    }
}
