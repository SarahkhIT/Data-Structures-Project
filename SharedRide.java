public class SharedRide extends Ride implements ISharedRide {   
    private LinkedList<IRider> participants;
    private int participantCount;

    public SharedRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime){
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        participants = new LinkedList<IRider>(); 
        participantCount = 0;
    }

    public LinkedList<IRider> getParticipants(){
        return participants;
    }

    public boolean addParticipant(IRider rider){  
        if (rider == null || hasRider(rider.getId()))
            return false;

        participants.findFirst();
        participants.insert(rider);
        participantCount++;
        return true;
    }

    public boolean removeParticipantById(int riderId) {
        participants.findFirst();
        IRider currentRider = participants.retrieve();
        while (currentRider != null){
            if (currentRider.getId() == riderId){
                participants.remove();
                participantCount--;
                return true;
            }
            if (participants.last()) {
                return false; 
            }
            participants.findNext();
            currentRider = participants.retrieve();
        }
        return false;
    }

    public boolean isEmpty() {
        return participants.empty();
    }

    public boolean hasRider(int riderId) {
        if (participants.empty())
            return false;

        participants.findFirst();
        IRider currentRider = participants.retrieve();
        
        while (currentRider != null) {
            if (currentRider.getId() == riderId) {
                return true;
            }
            if (participants.last()) {
                return false; 
            }
            participants.findNext();
            currentRider = participants.retrieve();
        }
        return false;
    }

    public String toString() {
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";

        return String.format("SharedRide ID: %d, Pickup: %s (%s), Dropoff: %s (%s), Driver ID: %s, Participants: %d", 
                             getRideId(), 
                             getPickupLocation(), getPickupTime().format(), 
                             getDropoffLocation(), getDropoffTime().format(), 
                             driverInfo, participantCount);
    }
}