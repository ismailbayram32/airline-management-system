package IsmailEmir;
import java.io.*;
import java.util.*;

public class FlightManager implements Serializable{
	private List<Flight> flights;
	
    public FlightManager() {
    	this.flights = DataManager.loadFlights();
    }
    
	public void createFlight(Flight f) {
		flights.add(f);
        System.out.println("Ucus basariyla olusturuldu: " + f.getFlightNum());
        DataManager.saveFlights(flights);
	}
	public void deleteFlight(String flightNum) {
		for (int i = 0; i < flights.size(); i++) {
            if (flights.get(i).getFlightNum().equals(flightNum)) {
                flights.remove(i); 
                System.out.println(flightNum + " numaralı uçuş başarıyla silindi.");
                DataManager.saveFlights(flights);
                return;
            }
        }
        System.out.println("Hata: " + flightNum + " numaralı uçuş listede bulunamadı.");
	}
	public void updateFlight(String flightNum, String newDate, String newHour, String newDuration) {
		for (Flight f : flights) {
	        if (f.getFlightNum().equals(flightNum)) {
	            f.setDate(newDate);
	            f.setHour(newHour);
	            f.setDuration(newDuration);
	            System.out.println("Sistem: " + flightNum + " numaralı uçuşun bilgileri güncellendi.");
	            DataManager.saveFlights(flights);
	            return;
	        }
	    }
	    System.out.println("Hata: Güncellenecek uçuş (ID: " + flightNum + ") bulunamadı.");
	}
 
	public List<Flight> getFlights() {
		return flights;
	}
	public Flight getFlightByNumber(String flightNum) {
 
        if (flights == null || flightNum == null) {
            return null;
        }

 
        for (Flight f : flights) {
 
            if (f.getFlightNum().trim().equalsIgnoreCase(flightNum.trim())) {
                return f;
            }
        }

        return null;
    }
	public List<Flight> getAvailableFlights() {
	    List<Flight> available = new ArrayList<>();
 
	    String today = java.time.LocalDate.now().toString(); 
	    for (Flight f : flights) {
 
	        if (f.getDate().compareTo(today) >= 0) {
	            available.add(f);
	        }
	    }
	    return available;
	}
}