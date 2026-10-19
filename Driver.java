// Author Sarah
public class Driver extends Person implements IDriver {

    private String vehiclePlate;
    private VehicleType vehicleType;

    public Driver(int id, String name, String phoneNo, LinkedList<IRide> rideHistory, String vehiclePlate,
            VehicleType vehicleType) {
        super(id, name, phoneNo, rideHistory);
        setVehiclePlate(vehiclePlate);
        this.vehicleType = vehicleType;

    }

    public String getVehiclePlate() {
        return vehiclePlate;
    }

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

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public int compareTo(IDriver other) { // CHECK IF 1 OR OTHER VALUE WITH MAIN
        int otherId = other.getId();
        if (this.getId() > otherId)
            return 1;
        else if (this.getId() < otherId)
            return -1;
        else
            return 0;
    }
}
