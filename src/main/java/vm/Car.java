package vm;
public class Car extends Vehicle{
	private int year;
	
	public Car(String vehicleId, String vehicleType, String manufacturer, double mileage, int year) {
		super(vehicleId, vehicleType, manufacturer, mileage);
		this.year = year;
	}
	
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	
	public double calculateMaintenanceCost() {
		if (year >= 2000 && year <= 2008) {
			return 4000.0;
		}
		else if(year >= 2009 && year <= 2016) {
			return 3000.0;
		}
		else if(year >= 2017 && year <= 2025) {
			return 2000.0;
		}
		else {
			return -1.0;
		}
	}
}


