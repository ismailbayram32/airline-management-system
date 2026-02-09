package IsmailEmir;

import java.util.*;
import javax.swing.SwingUtilities;

public class ReservationManager {
	private List<Reservation> reservations;
	
    public ReservationManager() {
        this.reservations = DataManager.loadReservations();
    }
    
    public Reservation makeReservation(Passenger p, Flight f, Seat s) {
        if (s.reserve()) {
            s.setOwnerID(p.getId());
            s.setFinalPaidPrice(s.getPrice());
     
            String resCode = "RES" + (reservations.size() + 1000);
            Reservation newRes = new Reservation(resCode, resCode, f, p, s, false);
            reservations.add(newRes);
     
            DataManager.saveReservations(this.reservations); 
            DataManager.saveFlights(DataManager.loadFlights());
     
            return newRes;
        }
        return null;
    }
     
    public void cancelReservation(String resCode, FlightManager fm) {
        Reservation targetRes = null;
        for (Reservation r : reservations) {
            if (r.getReservationCode().equals(resCode)) {
                targetRes = r;
            }
        }
        
        if (targetRes != null) {
            Flight masterFlight = fm.getFlightByNumber(targetRes.getFlight().getFlightNum());
            if (masterFlight != null) {
                Seat masterSeat = masterFlight.getPlane().getSeatByNumber(targetRes.getSeat().getSeatNum());
                if (masterSeat != null) {
                    masterSeat.setReserveStatus(false);
                    masterSeat.setOwnerID(null);
                }
            }
            reservations.remove(targetRes);
            DataManager.saveFlights(fm.getFlights());
            DataManager.saveReservations(this.reservations);
            System.out.println("İşlem: Referanslar güncellendi ve kaydedildi.");
        }
    }
	
	public List<Reservation> getReservations() {
		return reservations;
	}
 
	//Thread simülasyonu için senkron ve asenkron simülasyon metodu
	public void startSimulation(Flight f, boolean isSyncRequested, Runnable updateCallback) {
	    Seat[][] matrix = f.getPlane().getSeatMatrix();
	    int rowCount = matrix.length;
	    int colCount = matrix[0].length;
	    Random random = new Random();

 
	    for (int i = 0; i < 90; i++) {
	        final int passengerNum = i + 1;
	        Thread passengerThread = new Thread(() -> {
	            boolean success = false;
 
	            while (!success) {
	                int r = random.nextInt(rowCount);
	                int c = random.nextInt(colCount);
	                Seat targetSeat = matrix[r][c];
	                if (isSyncRequested) {
 
	                    success = targetSeat.reserve(); 
	                } else {
 
	                    if (!targetSeat.isReserveStatus()) {
 
	                        try { Thread.sleep(1); } catch (InterruptedException e) {}
	                        targetSeat.setReserveStatus(true); 
	                        success = true; 
	                    }
	                }
	                if (success) {
	                    System.out.println("Yolcu " + passengerNum + " koltuk " + targetSeat.getSeatNum() + " kaptı.");
 
	                    if (updateCallback != null) SwingUtilities.invokeLater(updateCallback);
	                }
	            }
	        });
	        passengerThread.start();
	    }
	}
}