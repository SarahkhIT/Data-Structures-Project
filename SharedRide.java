public class SharedRide extends Ride implements ISharedRide {
    
    // linked list to store multiple riders in a shared ride
    private LinkedList<IRider> participants;

    // calling parent constructor and initializing empty participants list
    public SharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot) {
        super(pickupLocation, dropoffLocation, timeSlot);
        this.participants = new LinkedList<>();
    }

    public LinkedList<IRider> getParticipants() {
        return participants;
    }

    // add a rider to the shared ride if they are not already in the list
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

        // traverse the list to avoid duplicate riders
        participants.findFirst();
        while (true) {
            IRider current = participants.retrieve();
            if (current != null && current.getId() == rider.getId()) {
                return false; 
            }
            if (participants.last()) {
                break;
            }
            participants.findNext();
        }

        participants.insert(rider);
        return true;
    }

    // search for a rider by ID and remove them from the linked list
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

    // return true if no participants are left in the shared ride
    public boolean isEmpty() {
        return participants == null || participants.empty();
    }

    // traverse the list to check if a specific rider is part of this ride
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
        // count total participants in the linked list for display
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
