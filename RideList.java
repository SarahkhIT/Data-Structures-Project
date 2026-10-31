public class RideList implements IRideList {

    private LinkedList<IRide> all_rides;

    public RideList() {
        all_rides = new LinkedList<>();
    }

    // Get all rides sorted alphabetically
    public LinkedList<IRide> getAllAlphabetically() {
        return all_rides;
    }

    // Return the total number of stored rides
    public int size() {
        return all_rides.size();
    }

    // Add a new ride in alphabetical order by pickup location
    public boolean addRide(IRide ride) {
        if (ride == null) {
            return false;
        }

        if (all_rides.empty()) {
            all_rides.insert(ride);
            return true;
        }

        all_rides.findFirst();
        IRide current;
        while (!all_rides.last()) {
            current = all_rides.retrieve();
            if (ride.compareTo(current) < 0) {
                all_rides.update(ride);
                all_rides.insert(current);
                return true;
            }
            all_rides.findNext();
        }
        current = all_rides.retrieve();
        if (ride.compareTo(current) < 0) {
            all_rides.update(ride);
            all_rides.insert(current);
        } else
            all_rides.insert(ride);
        return true;

    }

    // Remove a ride from the list using its ID
    public boolean removeRideById(int rideId) {
        if (all_rides.empty()) {
            return false;
        }

        all_rides.findFirst();
        while (true) {
            IRide current = all_rides.retrieve();
            if (current != null && current.getRideId() == rideId) {
                all_rides.remove();
                return true;
            }
            if (!all_rides.last()) {
                all_rides.findNext();
            } else {
                return false;
            }
        }
    }

    // Find all rides matching a specific pickup location
    public LinkedList<IRide> findByPickupLocation(String pickupLocation) {
        LinkedList<IRide> result = new LinkedList<>();
        if (pickupLocation == null || all_rides.empty()) {
            return result;
        }

        all_rides.findFirst();
        while (true) {
            IRide current = all_rides.retrieve();
            if (current != null && current.getPickupLocation() != null
                    && current.getPickupLocation().equalsIgnoreCase(pickupLocation)) {
                result.insert(current);
            }

            if (all_rides.last()) {
                break;
            }
            all_rides.findNext();
        }
        return result;
    }

    // check if a rider name matches the rider in a private ride
    private boolean isRiderInPrivateRide(IPrivateRide ride, String riderFullName) {
        return ride != null && ride.getRider() != null && ride.getRider().getName() != null
                && ride.getRider().getName().equalsIgnoreCase(riderFullName);
    }

    // check if a rider name is among participants in a shared ride
    private boolean isRiderInSharedRide(ISharedRide ride, String riderFullName) {
        if (ride == null) {
            return false;
        }

        LinkedList<IRider> participants = ride.getParticipants();
        if (participants == null || participants.empty()) {
            return false;
        }

        participants.findFirst();
        while (true) {
            IRider rider = participants.retrieve();
            if (rider != null && rider.getName() != null && riderFullName.equalsIgnoreCase(rider.getName())) {
                return true;
            }

            if (participants.last()) {
                break;
            }

            participants.findNext();
        }

        return false;
    }

    // Find all rides (private or shared) involving a specific rider name
    public LinkedList<IRide> findByRiderName(String riderFullName) {
        LinkedList<IRide> result = new LinkedList<>();

        if (riderFullName == null || all_rides.empty()) {
            return result;
        }

        all_rides.findFirst();
        while (true) {
            IRide current = all_rides.retrieve();
            boolean found = false;

            // Check if rider is in private ride
            if (current instanceof IPrivateRide) {
                found = isRiderInPrivateRide((IPrivateRide) current, riderFullName);
            }
            // Check if rider is in shared ride
            else if (current instanceof ISharedRide) {
                found = isRiderInSharedRide((ISharedRide) current, riderFullName);
            }

            if (found) {
                result.insert(current);
            }

            if (all_rides.last()) {
                break;
            }

            all_rides.findNext();
        }

        return result;
    }
}
