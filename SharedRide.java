//lena
public class SharedRide extends Ride implements ISharedRide {
    private LinkedList<IRider> participants; // List of riders sharing this ride

    public SharedRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        this.participants = new LinkedList<>();
    }

    // Add a new rider to the shared ride participants list
    public void addParticipant(IRider rider) {
        if (rider != null) {
            participants.insert(rider);
        }
    }

    // Remove a rider from the shared ride using their ID
    public boolean removeParticipantById(int riderId) {
        if (participants == null || participants.empty()) {
            return false;
        }
        participants.findFirst();
        while (true) {
            IRider r = participants.retrieve();
            if (r != null && r.getId() == riderId) {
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

    // Check if the shared ride has no riders left
    public boolean isEmpty() {
        return participants == null || participants.empty();
    }

    public LinkedList<IRider> getParticipants() {
        return participants;
    }

    public void setParticipants(LinkedList<IRider> participants) {
        this.participants = participants;
    }
}