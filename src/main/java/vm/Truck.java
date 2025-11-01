package vm;
public class Truck extends Vehicle{
	private int loadCapacity;
	
	public Truck(String vehicleId, String vehicleType, String manufacturer, double mileage, int loadCapacity) {
		super(vehicleId, vehicleType, manufacturer, mileage);
		this.loadCapacity = loadCapacity;
	}
	
	public int getLoadCapacity() {
		return loadCapacity;
	}
	public void setLoadCapacity(int loadCapacity) {
		this.loadCapacity = loadCapacity;
	}
	
	public double calculateMaintenanceCost() {
		int lc = this.loadCapacity;
		if(lc >= 1 && lc <= 5) {
			return 5000.0;
		}
		else if(lc >= 6 && lc <= 10) {
			return 7000.0;
		}
		else if(lc >= 11 && lc <= 15) {
			return 9000.0;
		}
		else if(lc >= 16 && lc <= 20) {
			return 11000.0;
		}
		else {
			return -1.0;
		}
	}
}