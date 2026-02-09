package IsmailEmir;
import java.io.*;

public class Reservation implements Serializable {
	private String reservationCode;
    private String dateOfReservation;
    private Flight flight;      
    private Passenger passenger; 
    private Seat seat;           
    private boolean isActive;
    
	public Reservation(String reservationCode, String dateOfReservation, Flight flight, Passenger passenger, Seat seat, boolean isActive) {
		this.reservationCode = reservationCode;
		this.dateOfReservation = dateOfReservation;
		this.flight = flight;
		this.passenger = passenger;
		this.seat = seat;
		this.isActive = isActive;
	}

	public String getReservationCode() {
		return reservationCode;
	}

	public String getDateOfReservation() {
		return dateOfReservation;
	}

	public Flight getFlight() {
		return flight;
	}

	public Passenger getPassenger() {
		return passenger;
	}

	public Seat getSeat() {
		return seat;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}
	
	public void cancel() {
        this.isActive = false;
        if (this.seat != null) {
            this.seat.setReserveStatus(false); 
        }
        System.out.println(reservationCode + " kodlu rezervasyon iptal edildi.");
    }
}
