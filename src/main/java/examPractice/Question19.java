package examPractice;
import java.util.Scanner;
public class Question19 {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the string");
		String input = sc.nextLine();
		
		if(!input.matches("[a-z]+")) {
			System.out.println(input +" not correct input");
			return;
		}
		
		StringBuilder result = new StringBuilder();
		
		for(char ch : input.toCharArray()) {
			char pair = (char) ('z' - (ch - 'a'));
			result.append(pair);
		}
		System.out.println(result);

	}

}
