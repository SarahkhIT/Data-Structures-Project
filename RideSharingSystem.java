import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class RideSharingSystem implements IRideSharingSystem {

    private IRiderList riderList;
    private IDriverList driverList;
    private IRideList rideList;

    public RideSharingSystem() {
        riderList = new RiderList();
        driverList = new DriverList();
        rideList = new RideList();
    }

    // Add a new rider to the rider list
    public boolean addRider(IRider rider) {
        if (rider == null)
            return false;
        return riderList.add(rider);
    }

    // Remove a rider by ID
    public boolean removeRider(int riderId) {
        if (riderList == null)
            return false;
        IRider rider = riderList.findById(riderId);
        if (rider != null) {
            // Cascade removal: Delete all rides associated with this rider
            LinkedList<IRide> allRides = rider.getRideHistory();
            if (allRides != null && !allRides.empty()) {
                allRides.findFirst();
                while (true) {
                    IRide ride = allRides.retrieve();
                    if (ride instanceof ISharedRide) {
                        ISharedRide sharedRide = (ISharedRide) ride;
                        sharedRide.removeParticipantById(riderId);
                        if (sharedRide.isEmpty()) {
                            rideList.removeRideById(ride.getRideId());
                        }
                    }
                    else if (ride instanceof IPrivateRide) {
                        IPrivateRide privateRide = (IPrivateRide) ride;
                        if (privateRide.getRider().getId() == riderId) {
                            rideList.removeRideById(ride.getRideId());
                        }
                
                    }
                    if (allRides.last()) {
                        break;
                    }
                    allRides.findNext();
                }
            }
        }
                return riderList.removeById(riderId);
    }

    // Search for a rider using ID
    public IRider searchRiderById(int riderId) {
        if (riderList == null)
            return null;
        return riderList.findById(riderId);
    }

    // Search for a rider using email
    public IRider searchRiderByEmail(String email) {
        if (riderList == null)
            return null;
        return riderList.findByEmail(email);
    }

    // Add a new driver to the driver list
    public boolean addDriver(IDriver driver) {
        if (driver == null)
            return false;
        if (driverList.findByVehiclePlate(driver.getVehiclePlate()) != null) {
            return false; // Duplicate vehicle plate found, insertion fails
        }
        return driverList.add(driver);
    }

    // Remove a driver by ID and perform cascade deletion of assigned rides
    public boolean removeDriver(int driverId) {
        if (driverList == null)
            return false;

        IDriver driver = driverList.findById(driverId);
        if (driver == null)
            return false;

        // Cascade removal: Delete all rides assigned to this driver
        LinkedList<IRide> allRides = driver.getRideHistory();
        if (allRides != null && !allRides.empty()) {
            allRides.findFirst();
            while (true) {
                IRide ride = allRides.retrieve();
                if (ride != null && ride.getDriver() != null && ride.getDriver().getId() == driverId) {
                    rideList.removeRideById(ride.getRideId());
                }
                if (allRides.last()) {
                    break;
                }
                allRides.findNext();
            }
        }

        return driverList.removeById(driverId);
    }

    // Search for a driver using ID
    public IDriver searchDriverById(int driverId) {
        if (driverList == null)
            return null;
        return driverList.findById(driverId);
    }

    // Search for a driver using vehicle plate number
    public IDriver searchDriverByVehiclePlate(String vehiclePlate) {
        if (driverList == null)
            return null;
        return driverList.findByVehiclePlate(vehiclePlate);
    }

    // Get all riders in the system
    public LinkedList<IRider> getAllRiders() {
        return riderList.getAll();
    }

    // Get all drivers in the system
    public LinkedList<IDriver> getAllDrivers() {
        return driverList.getAll();
    }

    // Get all rides sorted alphabetically by pickup location
    public LinkedList<IRide> getAllRidesAlphabetically() {
        return rideList.getAllAlphabetically();
    }

    // Search riders by home city
    public LinkedList<IRider> searchRidersByHomeCity(String city) {
        return riderList.findByHomeCity(city);
    }

    // Search riders by full name
    public LinkedList<IRider> searchRidersByName(String name) {
        return riderList.findByName(name);
    }

    // Search drivers by vehicle type
    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        return driverList.findByVehicleType(vehicleType);
    }

    // Search rides by pickup location
    public LinkedList<IRide> searchRidesByPickupLocation(String pickupLocation) {
        return rideList.findByPickupLocation(pickupLocation);
    }

    // Search rides involving a specific rider name
    public LinkedList<IRide> searchRidesByRiderName(String riderFullName) {
        return rideList.findByRiderName(riderFullName);
    }

    // Collect all riders sharing a ride at this pickup location
    public LinkedList<IRider> getSharedRideParticipants(String pickupLocation) {
        LinkedList<IRide> ridesAtLoc = rideList.findByPickupLocation(pickupLocation);
        LinkedList<IRider> participants = new LinkedList<>();

        if (ridesAtLoc == null || ridesAtLoc.empty()) {
            return participants;
        }

        ridesAtLoc.findFirst();
        while (true) {
            IRide currentRide = ridesAtLoc.retrieve();
            if (currentRide instanceof ISharedRide) {
                ISharedRide sharedRide = (ISharedRide) currentRide;
                LinkedList<IRider> rideParticipants = sharedRide.getParticipants();

                if (rideParticipants != null && !rideParticipants.empty()) {
                    rideParticipants.findFirst();
                    while (true) {
                        IRider rider = rideParticipants.retrieve();
                        if (rider != null) {
                            participants.insert(rider);
                        }
                        if (rideParticipants.last()) {
                            break;
                        }
                        rideParticipants.findNext();
                    }
                }
            }
            if (ridesAtLoc.last()) {
                break;
            }
            ridesAtLoc.findNext();
        }
        return participants;
    }

    // Helper method to check if two time intervals overlap
    private boolean isOverlapping(IDateTime p1, IDateTime d1, IDateTime p2, IDateTime d2) {
        return p1.compareTo(d2) < 0 && p2.compareTo(d1) < 0;
    }

    // Helper method to check schedule conflict for a person's ride history
    private boolean hasConflict(LinkedList<IRide> history, IDateTime pickupTime, IDateTime dropoffTime) {
        if (history == null || history.empty()) {
            return false;
        }
        history.findFirst();
        while (true) {
            IRide ride = history.retrieve();
            if (ride != null && isOverlapping(ride.getPickupTime(), ride.getDropoffTime(), pickupTime, dropoffTime)) {
                return true; // Conflict detected
            }
            if (history.last()) {
                break;
            }
            history.findNext();
        }
        return false;
    }

    // Schedule a private ride after checking for conflicts and save it to the driver's and rider's histories
    public boolean schedulePrivateRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
                                        String dropoffLocation, int riderId, int driverId) {
        IRider rider = riderList.findById(riderId);
        IDriver driver = driverList.findById(driverId);

        if (rider == null || driver == null) {
            return false;
        }

        // Check schedule conflict for driver and rider
        if (hasConflict(driver.getRideHistory(), pickupTime, dropoffTime)) {
            return false;
        }

        if (hasConflict(rider.getRideHistory(), pickupTime, dropoffTime)) {
            return false;
        }

        IPrivateRide privateRide = new PrivateRide(pickupLocation, dropoffLocation, pickupTime, dropoffTime, rider);
        privateRide.setDriver(driver);
        
        if (driver.getRideHistory() != null) {
            driver.getRideHistory().insert(privateRide);
        }

        if (rider.getRideHistory() != null) {
            rider.getRideHistory().insert(privateRide);
        }

        return rideList.addRide(privateRide);
    }

        // Schedule a shared ride after checking for conflicts and save it to the driver's and rider's histories
    public boolean scheduleSharedRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
                                       String dropoffLocation, int[] riderIds, int driverId) {
        if (riderIds == null || riderIds.length == 0) {
            return false;
        }

        IDriver driver = driverList.findById(driverId);
        if (driver == null) {
            return false;
        }

        // Check schedule conflict for driver
        if (hasConflict(driver.getRideHistory(), pickupTime, dropoffTime)) {
            return false;
        }

        // Validate riders existence and check conflict for each rider
        for (int i = 0; i < riderIds.length; i++) {
            IRider rider = riderList.findById(riderIds[i]);
            if (rider == null) {
                return false;
            }
            if (hasConflict(rider.getRideHistory(), pickupTime, dropoffTime)) {
                return false;
            }
        }

        ISharedRide sharedRide = new SharedRide(pickupLocation, dropoffLocation, pickupTime, dropoffTime);
        sharedRide.setDriver(driver);

        for (int i = 0; i < riderIds.length; i++) {
            IRider rider = riderList.findById(riderIds[i]);
            sharedRide.addParticipant(rider);

            if (rider.getRideHistory() != null) {
                rider.getRideHistory().insert(sharedRide);
            }
        }

        if (driver.getRideHistory() != null) {
            driver.getRideHistory().insert(sharedRide);
        }

        return rideList.addRide(sharedRide);
    }

    // Load riders from CSV file line by line
    public boolean loadRidersFromCSV(String filename) {
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            // Skip header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0) continue;

                String[] data = line.split(",");
                if (data.length >= 5) {
                    try{ 
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String email = data[2].trim();
                    String phone = data[3].trim();
                    String city = data[4].trim();

                    Rider rider = new Rider(id, name, phone, new LinkedList<IRide>(), email, city);
                    addRider(rider);
                    }
                    catch (IllegalArgumentException e) {
                     // Handle invalid data format, skip this rider and continue
                    }
                }
            }
            scanner.close();
            return true;
        } catch (FileNotFoundException e) {
            
            return false;
        }
    }

    // Load drivers from CSV file line by line
    public boolean loadDriversFromCSV(String filename) {
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            // Skip header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0) continue;

                String[] data = line.split(",");
                if (data.length >= 5) {
                    try{
                    int id = Integer.parseInt(data[0].trim());
                    String name = data[1].trim();
                    String phone = data[2].trim();
                    String plate = data[3].trim();
                    VehicleType vt = VehicleType.valueOf(data[4].trim().toUpperCase());

                    Driver driver = new Driver(id, name, phone, new LinkedList<IRide>(), plate, vt);
                    addDriver(driver);
                    }
                    catch (IllegalArgumentException e) {
                     // Handle invalid data format, skip this driver and continue
                    }
                }
            }
            scanner.close();
            return true;
        } catch (FileNotFoundException e) {
            
            return false;
        }
    }

    // Load rides from CSV file line by line
    public boolean loadRidesFromCSV(String filename) {
        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            // Skip header line
            if (scanner.hasNextLine()) {
                scanner.nextLine();
            }

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.length() == 0) continue;

                String[] data = line.split(",");
                if (data.length >= 6) {
                    try{
                    String type = data[0].trim();
                    String pLoc = data[1].trim();
                    IDateTime pTime = DateTime.parse(data[2].trim());
                    IDateTime dTime = DateTime.parse(data[3].trim());
                    String dLoc = data[4].trim();
                    int driverId = Integer.parseInt(data[5].trim());

                    if (type.equalsIgnoreCase("PRIVATE") && data.length >= 7) {
                        int riderId = Integer.parseInt(data[6].trim());
                        schedulePrivateRide(pLoc, pTime, dTime, dLoc, riderId, driverId);
                    } else if (type.equalsIgnoreCase("SHARED") && data.length >= 7) {
                        String[] rIdsStr = data[6].trim().split(";");
                        int[] rIds = new int[rIdsStr.length];
                        for (int i = 0; i < rIdsStr.length; i++) {
                            rIds[i] = Integer.parseInt(rIdsStr[i].trim());
                        }
                        scheduleSharedRide(pLoc, pTime, dTime, dLoc, rIds, driverId);
                    }
                }
                catch (Exception e) {
                     // Handle invalid data format, skip this ride and continue
                    }
                }
            }
            scanner.close();
            return true;
        } catch (FileNotFoundException e) {
            
            return false;
        }
    }
}
