package IsmailEmir;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
 
public class DataManager {
	 
    private static final String FLIGHT_FILE = "flights.dat";
    private static final String USER_FILE = "users.dat";
    private static final String RES_FILE = "reservations.dat";

 
    private static void save(String fileName, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(data);
        } catch (IOException e) {
            System.err.println(fileName + " yazma hatasi: " + e.getMessage());
        }
    }
 
 
    private static Object load(String fileName) {
        File f = new File(fileName);
        if (!f.exists()) return null;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }
 
 
    public static void saveFlights(List<Flight> list) { save(FLIGHT_FILE, list); }
    public static List<Flight> loadFlights() {
        Object o = load(FLIGHT_FILE);
        return (o != null) ? (List<Flight>) o : new ArrayList<>();
    }
 

    public static void saveUsers(List<User> list) { save(USER_FILE, list); }
    public static List<User> loadUsers() {
        Object o = load(USER_FILE);
        return (o != null) ? (List<User>) o : new ArrayList<>();
    }
 

    public static void saveReservations(List<Reservation> list) { save(RES_FILE, list); }
    public static List<Reservation> loadReservations() {
        Object o = load(RES_FILE);
        return (o != null) ? (List<Reservation>) o : new ArrayList<>();
    }
}