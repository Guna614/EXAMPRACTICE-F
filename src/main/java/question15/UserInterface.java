package question15;
import java.util.Scanner;
import java.util.HashMap;
public class UserInterface {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number of packages to register");
		int n = sc.nextInt();
		
		ParcelServiceSystem p = new ParcelServiceSystem();
		p.setSecurePackageMap(new HashMap<>());
		
		System.out.println("Enter the records (SecureCode:DeliveryStatus)");
		sc.nextLine();
		
		for(int i = 0; i < n; i++) {
			String s = sc.nextLine();
			String arr[] = s.split(":");
			p.registerParcel(arr[0], arr[1]);
		}
		
		System.out.println("Enter the secure code to verify status");
		String code = sc.next();
		sc.close();
		System.out.println(p.checkDeliveryStatus(code));
		

	}

}
