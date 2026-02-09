package IsmailEmir;

import java.io.Serializable;

public class Plane implements Serializable {
	private String planeID;
	private String planeModel;
	private int capacity;
	private Seat[][] seatMatrix;
	
	public Plane(String planeID, String planeModel, int capacity, Seat[][] seatMatrix) {
		this.planeID = planeID;
		this.planeModel = planeModel;
		this.capacity = capacity;
		this.seatMatrix = seatMatrix;
	}

	public String getPlaneID() {
		return planeID;
	}

	public String getPlaneModel() {
		return planeModel;
	}

	public int getCapacity() {
		return capacity;
	}

	public Seat[][] getSeatMatrix() {
		return seatMatrix;
	}
	
	public int getEmptySeatsCount() {
	    int count = 0;
	    for (Seat[] row : seatMatrix) {
	        for (Seat s : row) {
	            if (!s.isReserveStatus()) count++;
	        }
	    }
	    return count;
	}
	 
	public Seat getSeatByNumber(String seatNum) {
	    for (Seat[] row : seatMatrix) {
	        for (Seat s : row) {
	            if (s.getSeatNum().equals(seatNum)) return s;
	        }
	    }
	    throw new IllegalArgumentException("Koltuk bulunamadı: " + seatNum);
	}
}
