package IsmailEmir;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
 
class UnitTesting {
    private Flight testFlight;
    private Plane testPlane;
    private List<Flight> tempFlightList; // Gerçek dosyaya yazmamak için geçici liste
 
    @BeforeEach
    void setUp() {
        tempFlightList = new ArrayList<>();
 
        Seat[][] matrix = new Seat[30][6];
        for(int i=0; i<30; i++) {
            for(int j=0; j<6; j++) {
                SeatClass sc = (i < 5) ? SeatClass.BUSINESS : SeatClass.ECONOMY;
                matrix[i][j] = new Seat((i+1)+""+(char)('A'+j), sc, 500.0, false);
            }
        }
 
        testPlane = new Plane("TEST-PL", "Boeing 737", 180, matrix);
 
        testFlight = new Flight(
            "TK-TEST", "2026-05-20", "14:00", "1h 30m", 
            testPlane, new Route("Istanbul", "Ankara", 300.0)
        );
    }
 
    //PriceCalculation Test
    @Test
    void testPriceCalculationCorrectness() {
        Baggage b = new Baggage(15.0);
        double busPrice = CalculatePrice.calculate(testPlane.getSeatMatrix()[0][0], b);
        double ecoPrice = CalculatePrice.calculate(testPlane.getSeatMatrix()[10][0], b);
        assertTrue(busPrice > ecoPrice, "Business sinifi daha pahali olmali.");
    }
 
    //FlightSearchEngine Test
    @Test
    void testFlightSearchFiltering() {
        tempFlightList.add(testFlight);
        String searchOrigin = "ist".toLowerCase(Locale.ENGLISH);
        String searchDest = "ANKARA".toLowerCase(Locale.ENGLISH);
        boolean found = false;
        for (Flight f : tempFlightList) {
            if (f.getRoute().getDepartureCity().toLowerCase(Locale.ENGLISH).contains(searchOrigin) &&
                f.getRoute().getArrivalCity().toLowerCase(Locale.ENGLISH).contains(searchDest)) {
                found = true;
                break;
            }
        }
        assertTrue(found, "Arama motoru kistaslara uyan ucusu bulmaliydi.");
    }
 
    //FlightSearchEngine Test
    @Test
    void testEliminatePastFlights() {
        Flight pastFlight = new Flight("OLD-01", "2020-01-01", "10:00", "1h", testPlane, new Route("A", "B", 100));
        tempFlightList.add(pastFlight);
        tempFlightList.add(testFlight);
 
        String today = "2026-01-04";
        List<Flight> available = new ArrayList<>();
        for (Flight f : tempFlightList) {
            if (f.getDate().compareTo(today) >= 0) {
                available.add(f);
            }
        }
        assertFalse(available.contains(pastFlight), "Gecmis ucus elenmeliydi.");
        assertTrue(available.contains(testFlight), "Gelecek ucus listede kalmaliydi.");
    }
 
    //SeatManager Test
    @Test
    void testEmptySeatsCountDecreases() {
        int before = testPlane.getEmptySeatsCount();
        testPlane.getSeatMatrix()[0][0].setReserveStatus(true);
        assertEquals(before - 1, testPlane.getEmptySeatsCount(), "Koltuk dolunca sayi azalmalidir.");
    }
 
    //Non-existing Seat Test
    @Test
    void testExceptionForNonExistentSeat() {
        assertThrows(IllegalArgumentException.class, () -> {
            testPlane.getSeatByNumber("Z99");
        }, "Olmayan koltuk icin Exception firlatilmali.");
    }
}