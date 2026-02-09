package IsmailEmir;
import java.io.*;

public class Flight implements Serializable{
	private String flightNum;
    private String date;
    private String hour;
    private String duration;
    private Plane plane;
    private Route route;
    
	public Flight(String flightNum, String date, String hour, String duration, Plane plane, Route route) {
		this.flightNum = flightNum;
		this.date = date;
		this.hour = hour;
		this.duration = duration;
		this.plane = plane;
		this.route = route;
	}

	public Route getRoute() {
		return route;
	}

	public void setRoute(Route route) {
		this.route = route;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setHour(String hour) {
		this.hour = hour;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public String getFlightNum() {
		return flightNum;
	}

	public String getDate() {
		return date;
	}

	public String getHour() {
		return hour;
	}

	public String getDuration() {
		return duration;
	}

	public Plane getPlane() {
		return plane;
	}
}
