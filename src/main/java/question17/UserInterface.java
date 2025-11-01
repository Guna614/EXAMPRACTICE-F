package question17;
import java.util.Scanner;
import java.util.*;
public class UserInterface {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the booking Id:");
		String id = sc.next();
		System.out.println("Enter the session date:");
		String date = sc.next();
		String d[] = date.split("-");
		Date da = new Date(Integer.parseInt(d[0]), Integer.parseInt(d[1]), Integer.parseInt(d[2]));
		System.out.println("Enter the session type:");
		String sType = sc.next();
		System.out.println("Enter the number of participants:");
		int n = sc.nextInt();
		sc.close();
		
		YogaSessionBooking ybs = new YogaSessionBooking(id, da, sType, n);
		double cost = ybs.calculateYogaSessionCost();
		if(cost == 0) {
			System.out.println("Invalid Booking Details");
		}
		else {
			System.out.println("Booking Id:" + id);
			System.out.println("Session Dtae:" + date);
			System.out.println("Session Type:" + sType);
			System.out.println("Number of participants:"+ n);
			System.out.printf("Total Yoga Cost:%.1f", cost);
		}
		
	}

}
