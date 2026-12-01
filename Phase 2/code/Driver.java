public class Driver extends Person implements IDriver {
    private String vehiclePlate;
    private VehicleType vehicleType;

    public Driver(int id, String name, String phoneNumber, String vehiclePlate, VehicleType vehicleType) {
        super(id, name, phoneNumber);
        setVehiclePlate(vehiclePlate);
        setVehicleType(vehicleType);
    }

    @Override
    public String getVehiclePlate() {
        return vehiclePlate;
    }

    @Override
    public VehicleType getVehicleType() {
        return vehicleType;
    }
    
    @Override
    public int compareTo(IDriver other) {
        return Integer.compare(this.getId(), other.getId());
    }

    @Override
    public String toString() {
        return String.format("Driver [ID=%d, Name=%s, Phone=%s, Plate=%s, VehicleType=%s]",
                getId(), getName(), getPhoneNumber(), vehiclePlate, vehicleType);
    }
}
