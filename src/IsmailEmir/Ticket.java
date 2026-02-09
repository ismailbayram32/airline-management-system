package IsmailEmir;

public class Ticket {
	private String ticketID;
	private Reservation reservation;
	private double price;
	private Baggage baggage;
	private boolean baggageAllowance;
	
	public Ticket(String ticketID, Reservation reservation, double price, Baggage baggage, boolean baggageAllowance) {
		this.ticketID = ticketID;
		this.reservation = reservation;
		this.price = price;
		this.baggage = baggage;
		this.baggageAllowance = baggageAllowance;
	}

	public String getTicketID() {
		return ticketID;
	}

	public Reservation getReservation() {
		return reservation;
	}

	public double getPrice() {
		return price;
	}

	public Baggage getBaggage() {
		return baggage;
	}

	public boolean isBaggageAllowance() {
		return baggageAllowance;
	}

	@Override
	public String toString() {
		return "Ticket [ticketID=" + ticketID + ", reservation=" + reservation + ", price=" + price + ", baggage="
				+ baggage + ", baggageAllowance=" + baggageAllowance + "]";
	}
}
