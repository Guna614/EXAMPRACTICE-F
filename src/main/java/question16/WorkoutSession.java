package question16;

public class WorkoutSession {
	private String sessionId;
	private String exerciseType;
	private int reps;
	private int duration;
	
	public String getSessionId() {
		return sessionId;
	}
	public void setSessionId(String sessionId) {
		this.sessionId = sessionId;
	}
	
	public String getEcerciseType() {
		return exerciseType;
	}
	public void setExerciseType(String exerciseType) {
		this.exerciseType = exerciseType;
	}
	
	public int getReps() {
		return reps;
	}
	public void setReps(int reps) {
		this.reps = reps;
	}
	
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	
	public WorkoutSession(String sessionId,String exerciseType,int reps,int duration) {
		this.sessionId = sessionId;
		this.exerciseType = exerciseType;
		this.reps = reps;
		this.duration = duration;
	}
	public double calculateFitnessScore() {
		double score = -1;
		if(duration < 10) return score;
		switch(exerciseType) {
		case "pushup" : score = 1.2 * reps * duration;
		break;
		case "squat" : score = 1.0 * reps * duration;
		break;
		case "plank" : score = 1.5 * reps * duration;
		break;
		case "burpee" : score = 1.8 * reps * duration;
		break;
		default : score = 0.5 * reps * duration;
		}
		return score;
	}

}
