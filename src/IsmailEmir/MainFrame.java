package IsmailEmir;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public static final String LOGIN_KEY = "LOGIN";
    public static final String ADMIN_KEY = "ADMIN";
    public static final String USER_KEY = "USER";
    public static final String REGISTER_KEY = "REGISTER";
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainContainer = new JPanel(cardLayout);
 
    private FlightManager flightManager = new FlightManager();
    private UserManager userManager = new UserManager();
    private ReservationManager reservationManager = new ReservationManager();
    
    private UserPanel userPanel;
    private User loggedInUser;
	
    public MainFrame() {
        setTitle("Taklacı Havayolları Sistemi");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

 
        LoginPanel loginPanel = new LoginPanel(this, userManager);
        AdminPanel adminPanel = new AdminPanel(this, flightManager, userManager, reservationManager);
        userPanel = new UserPanel(this, flightManager, reservationManager);
        RegisterPanel registerPanel = new RegisterPanel(this, userManager);

        mainContainer.add(loginPanel, LOGIN_KEY);
        mainContainer.add(adminPanel, ADMIN_KEY);
        mainContainer.add(userPanel, USER_KEY);
        mainContainer.add(registerPanel, REGISTER_KEY);
        this.add(mainContainer);
        showScreen(LOGIN_KEY);
        setVisible(true);
    }

 
    public void showScreen(String key) {
        if (key.equals(USER_KEY)) {
            userPanel.updateUserInfo();
            userPanel.refreshTable(flightManager.getFlights());
        }
        cardLayout.show(mainContainer, key);
    }
    public FlightManager getFlightManager() {
        return flightManager;
    }
    
    public void openSeatSelection(Flight f) {
 
        SeatSelectionPanel seatPanel = new SeatSelectionPanel(this, f, this.reservationManager );
        seatPanel.setFlight(f); 
        seatPanel.refreshSeats();
 
        mainContainer.add(seatPanel, "SEAT_SELECTION");
        cardLayout.show(mainContainer, "SEAT_SELECTION");
    }
    public void setLoggedInUser(User user) { this.loggedInUser = user; }
    public User getLoggedInUser() { return loggedInUser; }
    
    public static void main(String[] argv) {
 
        SwingUtilities.invokeLater(() -> new MainFrame());
    }
}