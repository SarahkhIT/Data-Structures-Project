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
    
}
