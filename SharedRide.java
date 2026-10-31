// Represents a shared ride, which is a type of ride that can have multiple participants. It extends the Ride class and implements the ISharedRide interface.
public class SharedRide extends Ride implements ISharedRide {
    private LinkedList<IRider> participants;
    private int participantCount;

    // Constructor for SharedRide class that initializes the ride's attributes and
    // creates an empty list of participants
    public SharedRide(String pickupLocation, String dropoffLocation, IDateTime pickupTime, IDateTime dropoffTime) {
        super(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        participants = new LinkedList<IRider>();
        participantCount = 0;
    }

    // Returns the list of participants in this shared ride
    public LinkedList<IRider> getParticipants() {
        return participants;
    }

    // Adds a participant to the shared ride, returns true if successful, false if
    // the rider is null or already a participant
    public boolean addParticipant(IRider rider) {
        if (rider == null || hasRider(rider.getId()))
            return false;

        participants.findFirst();
        participants.insert(rider);
        participantCount++;
        return true;
    }

    // Removes a participant from the shared ride by their rider ID, returns true if
    // successful, false if the rider was not found
    public boolean removeParticipantById(int riderId) {
        participants.findFirst();
        IRider currentRider = participants.retrieve();
        while (currentRider != null) {
            if (currentRider.getId() == riderId) {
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

    // Checks if the shared ride has no participants
    public boolean isEmpty() {
        return participants.empty();
    }

    // Checks whether a rider with the specified ID is a participant in this shared
    // ride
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

    // String representation of the shared ride, including ride ID, pickup and
    // dropoff locations and times, driver ID, and number of participants
    public String toString() {
        String driverInfo = (getDriver() != null) ? (getDriver().getId() + "") : "None";

        return String.format("SharedRide ID: %d, Pickup: %s (%s), Dropoff: %s (%s), Driver ID: %s, Participants: %d",
                getRideId(),
                getPickupLocation(), getPickupTime().format(),
                getDropoffLocation(), getDropoffTime().format(),
                driverInfo, participantCount);
    }
}