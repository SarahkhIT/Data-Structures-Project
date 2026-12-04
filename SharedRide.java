import java.util.LinkedList;

public class SharedRide implements ISharedRide {

    private int rideId;
    private String pickupLocation;
    private String dropoffLocation;
    private ITimeSlot timeSlot;
    private LinkedList<IRider> participants;
    private IDriver driver;

    // constructor to save info and initialize participants list
    public SharedRide(int rideId, String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, LinkedList<IRider> participants, IDriver driver) {
        this.rideId = rideId;
        this.pickupLocation = pickupLocation;
        this.dropoffLocation = dropoffLocation;
        this.timeSlot = timeSlot;
        
        if (participants != null) {
            this.participants = participants;
        } else {
            this.participants = new LinkedList<>();
        }
        
        this.driver = driver;
    }

    public int getRideId() {
        return rideId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropoffLocation() {
        return dropoffLocation;
    }

    public void setDropoffLocation(String dropoffLocation) {
        this.dropoffLocation = dropoffLocation;
    }

    public ITimeSlot getTimeSlot() {
        return timeSlot;
    }

    public IDateTime getPickupTime() {
        if (timeSlot != null) {
            return timeSlot.getStartTime();
        }
        return null;
    }

    public IDateTime getDropoffTime() {
        if (timeSlot != null) {
            return timeSlot.getEndTime();
        }
        return null;
    }

    public IDriver getDriver() {
        return driver;
    }

    public void setDriver(IDriver driver) {
        this.driver = driver;
    }

    public LinkedList<IRider> getRiders() {
        return participants;
    }

    public LinkedList<IRider> getParticipants() {
        return participants;
    }

    public void setParticipants(LinkedList<IRider> participants) {
        this.participants = participants;
    }

    // add a new rider to the shared ride participants list without duplication
    public boolean addParticipant(IRider rider) {
        if (rider == null) {
            return false;
        }
        
        for (int i = 0; i < participants.size(); i++) {
            IRider r = participants.get(i);
            if (r.getId() == rider.getId()) {
                return false;
            }
        }
        
        participants.add(rider);
        return true;
    }

    // remove a rider from the shared ride using rider id
    public boolean removeParticipant(int riderId) {
        for (int i = 0; i < participants.size(); i++) {
            IRider r = participants.get(i);
            if (r.getId() == riderId) {
                participants.remove(i);
                return true;
            }
        }
        return false;
    }

    // required by interface to remove participant by id
    public boolean removeParticipantById(int riderId) {
        return removeParticipant(riderId);
    }

    // check if the rider exists in this shared ride
    public boolean hasRider(int riderId) {
        for (int i = 0; i < participants.size(); i++) {
            IRider r = participants.get(i);
            if (r.getId() == riderId) {
                return true;
            }
        }
        return false;
    }

    // check if the shared ride has no riders left
    public boolean isEmpty() {
        return participants == null || participants.isEmpty();
    }

    // compare rides to sort them alphabetically by pickup location, then by id
    public int compareTo(IRide other) {
        int result = this.pickupLocation.compareTo(other.getPickupLocation());
        if (result != 0) {
            return result;
        }
        
        if (this.rideId < other.getRideId()) {
            return -1;
        } else if (this.rideId > other.getRideId()) {
            return 1;
        } else {
            return 0;
        }
    }

    // return string of the shared ride
    public String toString() {
        return "SharedRide ID: " + rideId + ", Pickup: " + pickupLocation + ", Riders Count: " + participants.size();
    }
}
