package vm;
import java.util.Scanner;
public class UserInterface {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     try {
         System.out.println("Enter vehicle ID");
         String vehicleId = sc.nextLine();
         System.out.println("Enter vehicle manufacturer");
         String manufacturer = sc.nextLine();
         System.out.println("Enter vehicle mileage");
         double mileage = Double.parseDouble(sc.nextLine().trim());
         System.out.println("Enter vehicle type");
         String vehicleTypeInput = sc.nextLine();
         String vehicleType = vehicleTypeInput == null ? "" : vehicleTypeInput.trim();
         
         if (vehicleType.equalsIgnoreCase("Car")) {
             System.out.println("Enter vehicle manufacturing year");
             int year = Integer.parseInt(sc.nextLine().trim());
             Car car = new Car(vehicleId, vehicleType, manufacturer, mileage, year);
             double cost = car.calculateMaintenanceCost();
             System.out.println("Maintenance cost: " + cost);
         } else if (vehicleType.equalsIgnoreCase("Truck")) {
             System.out.println("Enter vehicle load capacity");
             int loadCapacity = Integer.parseInt(sc.nextLine().trim());
             Truck truck = new Truck(vehicleId, vehicleType, 
            		 manufacturer, mileage, loadCapacity);
             double cost = truck.calculateMaintenanceCost();
             System.out.println("Maintenance cost: " + cost);
         } else {
             System.out.println("Invalid vehicle type");
         }
     } finally {
         sc.close();
     }
 }
}