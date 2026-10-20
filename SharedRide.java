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
        if (rider == null || hasRider(rider.getId()))
            return false;

        participants.findFirst();
        participants.insert(rider);
        return true;
    }

    public boolean removeParticipantById(int riderId) {
        participants.findFirst();
        IRider currentRider = participants.retrieve();
        while (currentRider != null){
            if (currentRider.getId() == riderId){
                participants.remove();
                return true;
            }
            participants.findNext();
            currentRider = participants.retrieve();
        }
        return false;
    }

    public boolean isEmpty() {
        participants.findFirst();
        return participants.retrieve() == null;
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
            participants.findNext();
            currentRider = participants.retrieve();
        }
        return false;
    }

    @Override
    public String toString() {
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";

        int participantCount = 0;
        if (!participants.empty()) {
            participants.findFirst();
            participantCount++; // Count the first node
            
            while (!participants.last()) {
                participants.findNext();
                participantCount++; // Count each subsequent node
            }
        }

        return String.format("SharedRide ID: %d, Pickup: %s (%s), Dropoff: %s (%s), Driver ID: %s, Participants: %d", 
                             getRideId(), 
                             getPickupLocation(), getPickupTime().format(), 
                             getDropoffLocation(), getDropoffTime().format(), 
                             driverInfo, participantCount);
    }
}
