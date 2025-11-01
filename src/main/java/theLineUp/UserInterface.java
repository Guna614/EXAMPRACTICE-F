package theLineUp;
import java.util.*;
public class UserInterface {
    @SuppressWarnings("resource")
	public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	System.out.println("Enter the number of people in the line ");
    	int numberOfPeople = sc.nextInt();
    	
    	if(numberOfPeople <= 2) {
    		System.out.println( numberOfPeople+" is an invalid number of people" );
    		return;
    	}
    	
    	int[] badges = new int[numberOfPeople];
    	System.out.println("Enter the badge numbers");
    	
    	for(int i = 0; i< numberOfPeople; i++) {
    		int badge = sc.nextInt();
    		if(badge < 10 || badge > 99) {
    			System.out.println(badge+" is an invalid badge number");
    			return;
    		}
    		badges[i] = badge;
    	}
    	
    	Set<Integer> badgeSet = new HashSet<>();
    	for(int badge: badges) {
    		badgeSet.add(badge);
    	}
    	
    	boolean discountFound = false;
    	for(int badge : badges) {
    		if(badgeSet.contains(badge + 1)) {
    		int discount = badge + (badge + 1);
    		System.out.println("Discount Percentage: "+ discount);
    		discountFound = true;
    		break;
    		}
    	}
    	
    	if(!discountFound) {
    		System.out.println("No Discount");
    	}
    	sc.close();
    }
}