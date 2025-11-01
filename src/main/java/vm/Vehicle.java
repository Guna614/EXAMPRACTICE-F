package vm;
public abstract class Vehicle {
    private String vehicleId;
    private String vehicleType;
    private String manufacturer;
    private double mileage;

    public Vehicle(String vehicleId, String vehicleType, String manufacturer, double mileage) {
        this.vehicleId = vehicleId;
        this.vehicleType = vehicleType;
        this.manufacturer = manufacturer;
        this.mileage = mileage;
    }

    public String getVehicleId() {
        return vehicleId;
    }
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getVehicleType() {
        return vehicleType;
    }
    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getManufacturer() {
        return manufacturer;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public double getMileage() {
        return mileage;
    }
    public void setMileage(double mileage) {
        this.mileage = mileage;
    }
	public abstract double calculateMaintenanceCost();

}