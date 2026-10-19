public class SharedRide extends Ride implements ISharedRide {   
    private LinkedList<IRider> participants;

    public SharedRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime){
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.participants = new LinkedList<IRider>(); 
    }

    public LinkedList<IRider> getParticipants(){
        return participants;
    }

    public boolean addParticipant(IRider rider){
        if (rider == null) {
            return false;
        }
        return participants.add(rider);
    }

    public boolean removeParticipantById(int riderId) {
        for (int i = 0; i < participants.size(); i++) {
            IRider currentRider = participants.get(i);
            if (currentRider.getId() == riderId) {
                participants.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return participants.size() == 0;
    }

    public boolean hasRider(int riderId) {
        for (int i = 0; i < participants.size(); i++) {
            if (participants.get(i).getId() == riderId) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";

        return String.format("SharedRide [ID: %d, Pickup: %s (%s), Dropoff: %s (%s), Driver ID: %s, Participants: %d]", 
                             getRideId(), 
                             getPickupLocation(), getPickupTime().format(), 
                             getDropoffLocation(), getDropoffTime().format(), 
                             driverInfo, getParticipants().size());
    }
}
