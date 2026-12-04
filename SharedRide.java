public class SharedRide extends Ride implements ISharedRide {
    
    private LinkedList<IRider> participants;

    //  initialize shared ride details and participants list
    public SharedRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.participants = new LinkedList<>();
    }

    public LinkedList<IRider> getParticipants() {
        return participants;
    }

    // add a new rider to the shared ride participants list
    public boolean addParticipant(IRider rider) {
        if (rider == null) {
            return false;
        }
        
        if (participants == null) {
            participants = new LinkedList<>();
        }

        if (participants.empty()) {
            participants.insert(rider);
            return true;
        }

        participants.findFirst();
        while (true) {
            IRider current = participants.retrieve();
            if (current != null && current.getId() == rider.getId()) {
                return false; // already exists
            }
            if (participants.last()) {
                break;
            }
            participants.findNext();
        }

        participants.insert(rider);
        return true;
    }

    // remove a rider from the shared ride by ID 
    public boolean removeParticipantById(int riderId) {
        if (participants == null || participants.empty()) {
            return false;
        }

        participants.findFirst();
        while (true) {
            IRider current = participants.retrieve();
            if (current != null && current.getId() == riderId) {
                participants.remove();
                return true;
            }
            if (participants.last()) {
                break;
            }
            participants.findNext();
        }
        return false;
    }

    // check if the shared ride has no participants left
    public boolean isEmpty() {
        return participants == null || participants.empty();
    }

    // check if a specific rider participates in this shared ride
    public boolean hasRider(int riderId) {
        if (participants == null || participants.empty()) {
            return false;
        }

        participants.findFirst();
        while (true) {
            IRider current = participants.retrieve();
            if (current != null && current.getId() == riderId) {
                return true;
            }
            if (participants.last()) {
                break;
            }
            participants.findNext();
        }
        return false;
    }

    public String toString() {
        int count = 0;
        if (participants != null && !participants.empty()) {
            participants.findFirst();
            while (true) {
                count++;
                if (participants.last()) {
                    break;
                }
                participants.findNext();
            }
        }
        return "SharedRide ID: " + getRideId() + ", Pickup: " + getPickupLocation() + ", Participants Count: " + count;
    }
}
