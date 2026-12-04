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
    
    //ID given to the next successfully scheduled ride
    private int nextRideId;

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

    private <K extends Comparable<K>, T> boolean addToIndex(
            IBST<K, IBST<Integer, T>> index, K key, int id, T obj) {

        if (index.findKey(key)) // key exists so we add to its inner BST
            return index.retrieve().insert(id, obj);

        IBST<Integer, T> inner = new BST<Integer, T>(); // first object with this key
        inner.insert(id, obj);
        index.insert(key, inner);
        return true;
    }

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


    public LinkedList<IRider> getAllRiders()
    {
    return ridersById.inOrder();
    }

    public LinkedList<IDriver> getAllDrivers()
    {
    return driversById.inOrder();
    }

    public IRider searchRiderById(int riderId) {
        if (ridersById.findKey(riderId))
            return ridersById.retrieve();
        return null;
    }

    public IDriver searchDriverById(int driverId) {
        if (driversById.findKey(driverId))
            return driversById.retrieve();
        return null;
    }

    public LinkedList<IRider> searchRidersByName(String riderName) {
        if (ridersByName.findKey(riderName))
            return ridersByName.retrieve().inOrder();
        return new LinkedList<IRider>();
    }

    public LinkedList<IRider> searchRidersByHomeCity(String homeCity) {
        if (ridersByHomeCity.findKey(homeCity))
            return ridersByHomeCity.retrieve().inOrder();
        return new LinkedList<IRider>();
    }

    public LinkedList<IDriver> searchDriversByVehicleType(VehicleType vehicleType) {
        if (driversByVehicleType.findKey(vehicleType))
            return driversByVehicleType.retrieve().inOrder();
        return new LinkedList<IDriver>();
    }

    public boolean addRider(IRider rider) {
        if (rider == null || ridersById.findKey(rider.getId()))
            return false;

        ridersById.insert(rider.getId(), rider);
        addToIndex(ridersByName, rider.getName(), rider.getId(), rider);
        addToIndex(ridersByHomeCity, rider.getHomeCity(), rider.getId(), rider);
        return true;
    }

    public boolean addDriver(IDriver driver) {
        if (driver == null || driversById.findKey(driver.getId()) || driversByPlate.findKey(driver.getVehiclePlate()))
            return false;

        driversById.insert(driver.getId(), driver);
        driversByPlate.insert(driver.getVehiclePlate(), driver);
        addToIndex(driversByVehicleType, driver.getVehicleType(), driver.getId(), driver);
        return true;
    }

    public LinkedList <IRide> searchRidesByPickupLocation(String pickupLocation) {
        if (ridesByPickupLocation.findKey(pickupLocation))
            return ridesByPickupLocation.retrieve().inOrder();
        return new LinkedList<IRide>();
    }

    public int indexSize (IndexName index)
    {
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

        public int indexHeight (IndexName index) {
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
            if(!riderRides.empty()) {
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

}
