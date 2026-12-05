import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RideSharingSystem implements IRideSharingSystem {

    private IBST<Integer, IRider> ridersById;
    private IBST<String, IBST<Integer, IRider>> ridersByName;
    private IBST<String, IBST<Integer, IRider>> ridersByHomeCity;

    private IBST<Integer, IDriver> driversById;
    private IBST<String, IDriver> driversByPlate;
    private IBST<VehicleType, IBST<Integer, IDriver>> driversByVehicleType;

    private IBST<Integer, IRide> ridesById;
    private IBST<String, IBST<Integer, IRide>> ridesByPickupLocation;
    private IBST<IDateTime, IBST<Integer, IRide>> ridesByPickupTime;

    // ID given to the next successfully scheduled ride
    private int nextRideId;

    // Constructor initializes all the indexes and sets the next ride ID to 1
    public RideSharingSystem() {
        ridersById = new BST<Integer, IRider>();
        ridersByName = new BST<String, IBST<Integer, IRider>>();
        ridersByHomeCity = new BST<String, IBST<Integer, IRider>>();

        driversById = new BST<Integer, IDriver>();
        driversByPlate = new BST<String, IDriver>();
        driversByVehicleType = new BST<VehicleType, IBST<Integer, IDriver>>();

        ridesById = new BST<Integer, IRide>();
        ridesByPickupLocation = new BST<String, IBST<Integer, IRide>>();
        ridesByPickupTime = new BST<IDateTime, IBST<Integer, IRide>>();

        nextRideId = 1;
    }

    // Adds an object to the outer index, creating a new inner BST if necessary
    private <K extends Comparable<K>, T> boolean addToIndex(
            IBST<K, IBST<Integer, T>> index, K key, int id, T obj) {

        if (index.findKey(key)) // key exists so we add to its inner BST
            return index.retrieve().insert(id, obj);

        IBST<Integer, T> inner = new BST<Integer, T>(); // first object with this key
        inner.insert(id, obj);
        index.insert(key, inner);
        return true;
    }

    // Removes an object from the inner BST of the outer index, and removes the
    // outer key if the inner BST becomes empty
    private <K extends Comparable<K>, T> boolean removeFromIndex(
            IBST<K, IBST<Integer, T>> index, K key, int id) {

        if (!index.findKey(key))
            return false;

        IBST<Integer, T> inner = index.retrieve();
        if (!inner.removeKey(id))
            return false;

        if (inner.empty()) // no object left with this key
            index.removeKey(key);
        return true;
    }

    // Removes the rider, their private rides are deleted,
    // they are removed from their shared rides, and shared rides left with no
    // riders are deleted.
    public boolean removeRider(int riderId) {
        if (!ridersById.findKey(riderId))
            return false;
        IRider rider = ridersById.retrieve();

        // Work on a snapshot of the schedule
        LinkedList<IRide> rides = rider.getSchedule().inOrder();
        if (!rides.empty()) {
            rides.findFirst();
            while (true) {
                IRide ride = rides.retrieve();
                if (ride instanceof ISharedRide) {
                    ISharedRide shared = (ISharedRide) ride;
                    shared.removeParticipantById(riderId);
                    if (shared.isEmpty()) // this rider is the last rider left so the ride disappears
                        deleteRide(shared);
                } else {
                    deleteRide(ride); // private ride
                }
                if (rides.last())
                    break;
                rides.findNext();
            }
        }

        // Finally remove the rider from all of the rider indexes
        ridersById.removeKey(riderId);
        removeFromIndex(ridersByName, rider.getName(), riderId);
        removeFromIndex(ridersByHomeCity, rider.getHomeCity(), riderId);
        return true;
    }

    // Removes the ride from every index and from the schedules of its driver and
    // riders
    public boolean cancelRide(int rideId) {
        if (!ridesById.findKey(rideId))
            return false;
        deleteRide(ridesById.retrieve());
        return true;
    }

    // Removes the driver and deletes all their rides from every index and schedule
    public boolean removeDriver(int driverId) {
        if (!driversById.findKey(driverId))
            return false;
        IDriver driver = driversById.retrieve();

        // Snapshot of the schedule, since it changes as rides are deleted
        LinkedList<IRide> rides = driver.getSchedule().inOrder();
        if (!rides.empty()) {
            rides.findFirst();
            while (true) {
                deleteRide(rides.retrieve());
                if (rides.last())
                    break;
                rides.findNext();
            }
        }

        // Finally remove the driver from all of the driver indexes
        driversById.removeKey(driverId);
        driversByPlate.removeKey(driver.getVehiclePlate());
        removeFromIndex(driversByVehicleType, driver.getVehicleType(), driverId);
        return true;
    }

    // The rider and driver must exist and the time slot must not conflict with
    // either schedule (checked with getSchedule().findKey)
    // Returns the new ride ID, or -1 if any check fails (in which case nothing
    // changes)
    public int schedulePrivateRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int riderId,
            int driverId) {
        if (pickupLocation == null || dropoffLocation == null || timeSlot == null)
            return -1;
        if (!ridersById.findKey(riderId))
            return -1;
        IRider rider = ridersById.retrieve();
        if (!driversById.findKey(driverId))
            return -1;
        IDriver driver = driversById.retrieve();

        // One search per schedule if we find a match that means an overlapping ride
        // exists
        if (rider.getSchedule().findKey(timeSlot) || driver.getSchedule().findKey(timeSlot))
            return -1;

        // All checks passed, the rideID is assigned now
        IRide ride = new PrivateRide(nextRideId, pickupLocation, dropoffLocation, timeSlot, rider, driver);
        nextRideId++;

        storeRide(ride);
        rider.getSchedule().insert(timeSlot, ride);
        return ride.getRideId();
    }

    // Same rules for every rider; riderIds must hold at least two IDs and no
    // duplicates
    // If any check fails nothing changes and -1 is returned.
    public int scheduleSharedRide(String pickupLocation, String dropoffLocation, ITimeSlot timeSlot, int[] riderIds,
            int driverId) {
        if (pickupLocation == null || dropoffLocation == null || timeSlot == null
                || riderIds == null || riderIds.length < 2)
            return -1;
        if (!driversById.findKey(driverId))
            return -1;
        IDriver driver = driversById.retrieve();
        if (driver.getSchedule().findKey(timeSlot))
            return -1;

        // Check every rider before changing anything
        // A temporary BST detects duplicate IDs, insert returns false if the ID is
        // already in it
        IBST<Integer, Boolean> seen = new BST<Integer, Boolean>();
        IRider[] riders = new IRider[riderIds.length];
        for (int i = 0; i < riderIds.length; i++) {
            if (!seen.insert(riderIds[i], true))
                return -1; // duplicate rider ID
            if (!ridersById.findKey(riderIds[i]))
                return -1; // unknown rider
            riders[i] = ridersById.retrieve();
            if (riders[i].getSchedule().findKey(timeSlot))
                return -1; // rider has an overlapping ride
        }

        // All checks passed
        ISharedRide ride = new SharedRide(nextRideId, pickupLocation, dropoffLocation, timeSlot, driver);
        nextRideId++;

        for (int i = 0; i < riders.length; i++) {
            ride.addParticipant(riders[i]);
            riders[i].getSchedule().insert(timeSlot, ride);
        }
        storeRide(ride);
        return ride.getRideId();
    }

    // Rides from <= pickup date/time <= to, sorted by pickup date/time, then ride
    // ID
    // The pickup-time index is range searched, then each inner BST, already sorted
    // by ride ID, is appended in order.
    public LinkedList<IRide> searchRidesByPickupTimeRange(IDateTime from, IDateTime to) {
        LinkedList<IRide> result = new LinkedList<IRide>();
        if (from == null || to == null)
            return result;

        LinkedList<IBST<Integer, IRide>> groups = ridesByPickupTime.rangeSearch(from, to);
        if (groups.empty())
            return result;

        groups.findFirst();
        while (true) {
            appendAll(result, groups.retrieve().inOrder());
            if (groups.last())
                break;
            groups.findNext();
        }
        return result;
    }

    // Drivers of the vehicle type with no ride overlapping the time slot, sorted by
    // ID
    // The inner BST of that vehicle type is traversed in order and each driver is
    // tested with one search of their schedule
    public LinkedList<IDriver> findAvailableDrivers(ITimeSlot timeSlot, VehicleType vehicleType) {
        LinkedList<IDriver> result = new LinkedList<IDriver>();
        if (timeSlot == null || vehicleType == null || !driversByVehicleType.findKey(vehicleType))
            return result;

        LinkedList<IDriver> drivers = driversByVehicleType.retrieve().inOrder();
        if (drivers.empty())
            return result;

        drivers.findFirst();
        while (true) {
            IDriver driver = drivers.retrieve();
            if (!driver.getSchedule().findKey(timeSlot)) // no overlapping ride
                result.insert(driver);
            if (drivers.last())
                break;
            drivers.findNext();
        }
        return result;
    }

    // Adds a new ride to the ride indexes and to its driver's schedule
    // The riders' schedules are updated by the caller
    private void storeRide(IRide ride) {
        int id = ride.getRideId();
        ridesById.insert(id, ride);
        addToIndex(ridesByPickupLocation, ride.getPickupLocation(), id, ride);
        addToIndex(ridesByPickupTime, ride.getTimeSlot().getStart(), id, ride);
        ride.getDriver().getSchedule().insert(ride.getTimeSlot(), ride);
    }

    // Deletes a ride from every index and from the schedules of its driver and
    // riders
    private void deleteRide(IRide ride) {
        int id = ride.getRideId();
        ITimeSlot slot = ride.getTimeSlot();

        ridesById.removeKey(id);
        removeFromIndex(ridesByPickupLocation, ride.getPickupLocation(), id);
        removeFromIndex(ridesByPickupTime, slot.getStart(), id);
        ride.getDriver().getSchedule().removeKey(slot);

        if (ride instanceof ISharedRide) {
            LinkedList<IRider> participants = ((ISharedRide) ride).getParticipants();
            if (!participants.empty()) {
                participants.findFirst();
                while (true) {
                    participants.retrieve().getSchedule().removeKey(slot);
                    if (participants.last())
                        break;
                    participants.findNext();
                }
            }
        } else {
            ((IPrivateRide) ride).getRider().getSchedule().removeKey(slot);
        }
    }

    // Appends every element of source, in order, to the end of destination
    private <E> void appendAll(LinkedList<E> destination, LinkedList<E> source) {
        if (source.empty())
            return;
        source.findFirst();
        while (true) {
            destination.insert(source.retrieve()); // current is the last node
            if (source.last())
                break;
            source.findNext();
        }
    }

    // Returns all riders, sorted by ID
    public LinkedList<IRider> getAllRiders() {
        return ridersById.inOrder();
    }

    // Returns all drivers, sorted by ID
    public LinkedList<IDriver> getAllDrivers() {
        return driversById.inOrder();
    }

    // Searches for a rider by ID, returning null if not found
    public IRider searchRiderById(int riderId) {
        if (ridersById.findKey(riderId))
            return ridersById.retrieve();
        return null;
    }

    // Searches for a driver by ID, returning null if not found
    public IDriver searchDriverById(int driverId) {
        if (driversById.findKey(driverId))
            return driversById.retrieve();
        return null;
    }

    // Searches for riders by name and returns an empty list if none are found
    public LinkedList<IRider> searchRidersByName(String riderName) {
        if (ridersByName.findKey(riderName))
            return ridersByName.retrieve().inOrder();
        return new LinkedList<IRider>();
    }

    // Searches for a rider by home city, returning an empty list if not found
    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        if (ridersByHomeCity.findKey(homeCity))
            return ridersByHomeCity.retrieve().inOrder();
        return new LinkedList<IRider>();
    }

    // Searches for drivers by vehicle type, returning an empty list if none are
    // found
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        if (driversByVehicleType.findKey(vehicleType))
            return driversByVehicleType.retrieve().inOrder();
        return new LinkedList<IDriver>();
    }

    // Adds a new rider and returns false if the ID already exists or if the rider
    // is null
    public boolean addRider(IRider rider) {
        if (rider == null || ridersById.findKey(rider.getId()))
            return false;

        ridersById.insert(rider.getId(), rider);
        addToIndex(ridersByName, rider.getName(), rider.getId(), rider);
        addToIndex(ridersByHomeCity, rider.getHomeCity(), rider.getId(), rider);
        return true;
    }

    // Adds driver to the system, returning false if the ID or vehicle plate already
    // exists or if the object is null
    public boolean addDriver(IDriver driver) {
        if (driver == null || driversById.findKey(driver.getId()) || driversByPlate.findKey(driver.getVehiclePlate()))
            return false;

        driversById.insert(driver.getId(), driver);
        driversByPlate.insert(driver.getVehiclePlate(), driver);
        addToIndex(driversByVehicleType, driver.getVehicleType(), driver.getId(), driver);
        return true;
    }

    // Searches for rides by pickup location, returning an empty list if not found
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        if (ridesByPickupLocation.findKey(pickupLocation))
            return ridesByPickupLocation.retrieve().inOrder();
        return new LinkedList<IRide>();
    }

    // Returns the number of keys in the chosen index
    public int indexSize(IndexName index) {
        switch (index) {
            case RIDERS_BY_ID:
                return ridersById.size();
            case RIDERS_BY_NAME:
                return ridersByName.size();
            case RIDERS_BY_HOME_CITY:
                return ridersByHomeCity.size();
            case DRIVERS_BY_ID:
                return driversById.size();
            case DRIVERS_BY_PLATE:
                return driversByPlate.size();
            case DRIVERS_BY_VEHICLE_TYPE:
                return driversByVehicleType.size();
            case RIDES_BY_ID:
                return ridesById.size();
            case RIDES_BY_PICKUP_LOCATION:
                return ridesByPickupLocation.size();
            case RIDES_BY_PICKUP_TIME:
                return ridesByPickupTime.size();
            default:
                throw new IllegalArgumentException("Invalid index name");
        }
    }

    // Returns the height of the chosen index (the number of nodes on its longest
    // path)
    public int indexHeight(IndexName index) {
        switch (index) {
            case RIDERS_BY_ID:
                return ridersById.height();
            case RIDERS_BY_NAME:
                return ridersByName.height();
            case RIDERS_BY_HOME_CITY:
                return ridersByHomeCity.height();
            case DRIVERS_BY_ID:
                return driversById.height();
            case DRIVERS_BY_PLATE:
                return driversByPlate.height();
            case DRIVERS_BY_VEHICLE_TYPE:
                return driversByVehicleType.height();
            case RIDES_BY_ID:
                return ridesById.height();
            case RIDES_BY_PICKUP_LOCATION:
                return ridesByPickupLocation.height();
            case RIDES_BY_PICKUP_TIME:
                return ridesByPickupTime.height();
            default:
                throw new IllegalArgumentException("Invalid index name");
        }
    }

    // Returns all rides sorted first by pickup location, then by ride ID. The outer
    // BST is traversed in order and each inner BST, already sorted by ride ID, is
    // appended in order.
    public LinkedList<IRide> getAllRidesAlphabetically() {
        LinkedList<IRide> allRides = new LinkedList<>();
        LinkedList<IBST<Integer, IRide>> locations = this.ridesByPickupLocation.inOrder();
        if (locations.empty()) {
            return allRides;
        }
        locations.findFirst();
        while (true) {
            LinkedList<IRide> inner = locations.retrieve().inOrder();
            inner.findFirst();
            while (true) {
                allRides.insert(inner.retrieve());
                if (inner.last()) {
                    break;
                }
                inner.findNext();
            }
            if (locations.last()) {
                break;
            }
            locations.findNext();
        }
        return allRides;
    }

    // Returns all participants of a shared ride by ride ID, or an empty list if the
    // ride is not found or is not a shared ride
    public LinkedList<IRider> getSharedRideParticipants(int rideId) {
        if (!ridesById.findKey(rideId)) {
            return new LinkedList<IRider>();
        }
        IRide ride = ridesById.retrieve();
        if (ride instanceof ISharedRide) {
            ISharedRide sharedRide = (ISharedRide) ride;
            return sharedRide.getParticipants();
        }
        return new LinkedList<IRider>();
    }

    // Searches for rides by rider name, returning an empty list if no rides are
    // found. The method first searches for riders by name, then retrieves their
    // schedules and collects all rides into a single list.
    // Duplicates are removed and the rides are sorted by ride ID.
    public LinkedList<IRide> searchRidesByRiderName(String riderName) {
        IBST<Integer, IRide> rides = new BST<Integer, IRide>();
        LinkedList<IRider> riders = searchRidersByName(riderName);
        if (riders.empty()) {
            return new LinkedList<IRide>();
        }
        riders.findFirst();
        while (true) {
            IRider rider = riders.retrieve();
            LinkedList<IRide> riderRides = rider.getSchedule().inOrder();
            if (!riderRides.empty()) {
                riderRides.findFirst();
                while (true) {
                    IRide ride = riderRides.retrieve();
                    rides.insert(ride.getRideId(), ride);
                    if (riderRides.last()) {
                        break;
                    }
                    riderRides.findNext();
                }
            }
            if (riders.last()) {
                break;
            }
            riders.findNext();
        }

        return rides.inOrder();

    }

    // Returns the number of key comparisons made when searching the rider ID index
    // for this ID
    public int nbKeyCompRiderById(int riderId) {
        return ridersById.nbKeyComp(riderId);
    }

    // Loads riders from a CSV file, returning the number of riders successfully
    // loaded, or -1 if the file cannot be opened. Each line of the file should
    // contain rider data in the format: ID, Name, Email, Phone Number, Home City.
    public int loadRidersFromCSV(String filePath) {
        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);
            int count = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0)
                    continue; // skip empty lines

                String[] data = line.split(",");
                if (data.length >= 5) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        String email = data[2].trim();
                        String phoneNo = data[3].trim();
                        String homeCity = data[4].trim();

                        if (addRider(new Rider(id, name, email, phoneNo, homeCity))) {
                            count++;
                        }
                    } catch (IllegalArgumentException e) {
                        // Skip invalid rider data
                        continue;
                    }
                }
            }
            scanner.close();
            return count;
        } catch (FileNotFoundException e) {
            return -1; // file cannot be opened
        }
    }

    // Loads drivers from a CSV file, returning the number of drivers successfully
    // loaded, or -1 if the file cannot be opened. Each line of the file should
    // contain driver data in the format: ID, Name, Phone Number, Vehicle Plate,
    // Vehicle Type.
    public int loadDriversFromCSV(String filePath) {
        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);
            int count = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0)
                    continue; // skip empty lines

                String[] data = line.split(",");
                if (data.length >= 5) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        String phoneNo = data[2].trim();
                        String vehiclePlate = data[3].trim();
                        VehicleType vehicleType = VehicleType.valueOf(data[4].trim());

                        if (addDriver(new Driver(id, name, phoneNo, vehiclePlate, vehicleType))) {
                            count++;
                        }
                    } catch (IllegalArgumentException e) {
                        // Skip invalid driver data
                        continue;
                    }
                }
            }
            scanner.close();
            return count;
        } catch (FileNotFoundException e) {
            return -1; // file cannot be opened
        }
    }

    // Loads rides from a CSV file, returning the number of rides successfully
    // loaded, or -1 if the file cannot be opened. Each line of the file should
    // contain ride data in the format: Type (PRIVATE or SHARED), Pickup Location,
    // Pickup Date/Time, Drop-off Date/Time, Drop-off Location, Driver ID, and for
    // PRIVATE rides: Rider ID; for SHARED rides: a semicolon-separated list of
    // Rider IDs.
    public int loadRidesFromCSV(String filename) {
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);
            int count = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0)
                    continue;

                String[] data = line.split(",");
                if (data.length >= 6) {
                    try {
                        String type = data[0].trim();
                        String pLoc = data[1].trim();
                        IDateTime pTime = DateTime.parse(data[2].trim());
                        IDateTime dTime = DateTime.parse(data[3].trim());
                        String dLoc = data[4].trim();
                        int driverId = Integer.parseInt(data[5].trim());
                        ITimeSlot timeSlot = new TimeSlot(pTime, dTime);
                        int rideId = -1;

                        if (type.equalsIgnoreCase("PRIVATE") && data.length >= 7) {
                            int riderId = Integer.parseInt(data[6].trim());
                            rideId = schedulePrivateRide(pLoc, dLoc, timeSlot, riderId, driverId);
                        } else if (type.equalsIgnoreCase("SHARED") && data.length >= 7) {
                            String[] rIdsStr = data[6].trim().split(";");
                            int[] rIds = new int[rIdsStr.length];
                            for (int i = 0; i < rIdsStr.length; i++) {
                                rIds[i] = Integer.parseInt(rIdsStr[i].trim());
                            }
                            rideId = scheduleSharedRide(pLoc, dLoc, timeSlot, rIds, driverId);
                        }
                        if (rideId != -1) {
                            count++;
                        }
                    } catch (Exception e) {
                        // Handle invalid data format, skip this ride and continue
                    }
                }
            }
            scanner.close();
            return count;
        } catch (FileNotFoundException e) {

            return -1;
        }
    }

}
