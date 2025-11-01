package examPractice;

import java.util.*;

public class Question18{
    @SuppressWarnings("resource")
	public static void main(String[] args) {
    	Scanner sc = new Scanner(System.in);
    	
    	System.out.println("Enter the numbers:");
    	String inputLine= sc.nextLine();
    	String[] tokens = inputLine.split(" ");
    	
    	List<Integer> numbers = new ArrayList<>();
    	for (String token: tokens) {
    		int num;
    		try {
    			num = Integer.parseInt(token);
    		} catch(NumberFormatException e) {
    			continue;
    		}
    		
    		if(num < 0) {
    			System.out.println("The input"+ num +" is invalid");
    			return;
    		}
    		numbers.add(num);
    	}
    	
    	boolean isFound = false;//
    	for (int num : numbers) {
    		if (num < 10) continue;
    		
    		int sum = 0;//6
    		int temp = num;
    		while (temp > 0) {
    			sum += temp % 10;
    			temp = temp / 10;
    		}
    		if (numbers.contains(sum)) {
    			System.out.println(num + " - " + sum);
    			isFound = true;
    		}
    		
    	}
    	if(!isFound) {
    		System.out.println("No match found in the given numbers " + String.join(" ", tokens));
    	}
    }
	}
