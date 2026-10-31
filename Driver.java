// Author Sarah
public class Driver extends Person implements IDriver {

    private String vehiclePlate;
    private VehicleType vehicleType;

    // Constructor for the Driver class, initializes the driver's attributes and
    // calls the superclass constructor
    public Driver(int id, String name, String phoneNo, LinkedList<IRide> rideHistory, String vehiclePlate,
            VehicleType vehicleType) {
        super(id, name, phoneNo, rideHistory);
        setVehiclePlate(vehiclePlate);
        this.vehicleType = vehicleType;

    }

    // Returns the vehicle plate of the driver
    public String getVehiclePlate() {
        return vehiclePlate;
    }

    // Sets the vehicle plate of the driver with checks for validity (must be
    // exactly 3 uppercase letters followed by 4 digits)
    public void setVehiclePlate(String vehiclePlate) {
        if (vehiclePlate == null || vehiclePlate.length() != 7)
            throw new IllegalArgumentException("Vehicle plate must not be null and must contain exactly 7 characters.");

        for (int i = 0; i < 3; i++)
            if (!Character.isUpperCase(vehiclePlate.charAt(i)) || !Character.isLetter(vehiclePlate.charAt(i)))
                throw new IllegalArgumentException("First 3 characters must be uppercase letters.");

        for (int i = 3; i < 7; i++)
            if (!Character.isDigit(vehiclePlate.charAt(i)))
                throw new IllegalArgumentException("Last 4 characters must be digits.");

        this.vehiclePlate = vehiclePlate;
    }

    // Returns the vehicle type of the driver
    public VehicleType getVehicleType() {
        return vehicleType;
    }

    // Sets the vehicle type of the driver
    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    // Compares this driver with another driver based on driver ID, returning a
    // negative integer, zero, or a positive integer as this driver's ID is less
    // than, equal to, or greater than the other driver's ID, respectively
    @Override
    public int compareTo(IDriver other) {
        int otherId = other.getId();
        if (this.getId() > otherId)
            return 1;
        else if (this.getId() < otherId)
            return -1;
        else
            return 0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Vehicle Plate: " + vehiclePlate + " | Vehicle Type: " + vehicleType;
    }
}
