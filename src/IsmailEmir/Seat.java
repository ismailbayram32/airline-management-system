package IsmailEmir;
import java.io.*;

public class Seat implements Serializable{
	private String seatNum;
    private SeatClass type;
    private double price;
    private boolean reserveStatus;
    
    private String ownerID;
    private double baggageWeight;
    private double finalPaidPrice;
    
	public Seat(String seatNum, SeatClass type, double price, boolean reserveStatus) {
		this.seatNum = seatNum;
		this.type = type;
		this.price = price;
		this.reserveStatus = reserveStatus;
		this.ownerID = null;
	}

	public String getSeatNum() {
		return seatNum;
	}

	public String getOwnerID() {
		return ownerID;
	}

	public void setOwnerID(String ownerID) {
		this.ownerID = ownerID;
	}

	public double getBaggageWeight() {
		return baggageWeight;
	}

	public void setBaggageWeight(double baggageWeight) {
		this.baggageWeight = baggageWeight;
	}

	public double getFinalPaidPrice() {
		return finalPaidPrice;
	}

	public void setFinalPaidPrice(double finalPaidPrice) {
		this.finalPaidPrice = finalPaidPrice;
	}

	public SeatClass getType() {
		return type;
	}

	public void setReserveStatus(boolean reserveStatus) {
		this.reserveStatus = reserveStatus;
	}

	public double getPrice() {
		return price;
	}

	public boolean isReserveStatus() {
		return reserveStatus;
	}
	
	public synchronized boolean reserve() {
		if (!reserveStatus) {
            this.reserveStatus = true;
            return true;
        }
        return false;
	}
	
	public void cancel() {
		this.reserveStatus = false;
	}
}
