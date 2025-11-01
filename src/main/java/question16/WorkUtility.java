package question16;

public class WorkUtility {
	public WorkoutSession extractSessionDetails(String sessionDetails) {
		String[] arr = sessionDetails.split(":");
		int reps = Integer.parseInt(arr[2]);
		int duration = Integer.parseInt(arr[3]);
		WorkoutSession obj = null;
		if(arr[1].equals("pushup") || arr[1].equals("plank") || arr[1].equals("squat") ||
				arr[1].equals("burpee") || arr[1].equals("Unknown exercise type")) {
			obj = new WorkoutSession(arr[0], arr[1], reps, duration);
		}
		return obj;
	}

}
