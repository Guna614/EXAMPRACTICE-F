package question16;
import java.util.*;

public class UserInterface {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter workout details:");
		String s = sc.next();
		sc.close();
		
		WorkUtility u = new WorkUtility();
		WorkoutSession ws = u.extractSessionDetails(s);
		
		if(ws == null) {
			System.out.println("Invalid Session Details");
			return;
		}
		
		double score = ws.calculateFitnessScore();
		if(score == -1) {
			System.out.println("Invalid Session Details");
		}
		else {
			System.out.println("Workout Summary:");
			System.out.println("Session Id :" + ws.getSessionId());
			System.out.println("Exercise Type :"+ ws.getEcerciseType());
			System.out.println("Reps :"+ ws.getReps());
			System.out.println("Duration (min) :"+ ws.getDuration());
			System.out.printf("Fitness Score : %.2f",score );
		}

	}

}
