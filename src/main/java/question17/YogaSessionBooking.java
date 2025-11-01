package question17;
import java.util.Date;

public class YogaSessionBooking {
	private String bookingId;
	private Date sessionDate;
	private String sessionType;
	private int numberOfParticipant;
	
	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}
	public String getBookingId() {
		return bookingId;
	}
	
	public void setSessionDate(Date sessionDate) {
		this.sessionDate = sessionDate;
	}
	public Date getSessionDate() {
		return sessionDate;
	}
	
	public void setSessionType(String sessionType) {
		this.sessionType = sessionType;
	}
	public String getSessionType(){
		return sessionType;
	}
	
	public void setNumberOfParticipant(int numberOfParticipant) {
		this.numberOfParticipant = numberOfParticipant;
	}
	public int getNumberOfParticipant() {
		return numberOfParticipant;
	}
	
	public YogaSessionBooking(String bookingId, Date sessionDate, String sessionType, int numberOfParticipant) {
		this.bookingId = bookingId;
		this.sessionDate = sessionDate;
		this.sessionType = sessionType;
		this.numberOfParticipant = numberOfParticipant;
	}
	
	public double calculateYogaSessionCost() {
		double cost = 0;
		if(!(numberOfParticipant >= 1 && numberOfParticipant <= 10)) {
			return cost;
		}
		if(sessionType.equalsIgnoreCase("basic")){
			cost += numberOfParticipant * 500;
		}
		else if(sessionType.equalsIgnoreCase("Intermediate")) {
			cost += numberOfParticipant * 1500;
		}
		else if(sessionType.equalsIgnoreCase("advanced")) {
			cost += numberOfParticipant * 4500;
		}
		else {}
		return cost;
	}

}
