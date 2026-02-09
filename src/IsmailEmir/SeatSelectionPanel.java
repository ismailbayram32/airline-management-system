package IsmailEmir;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
 
public class SeatSelectionPanel extends JPanel {
    private MainFrame frame;
    private Flight flight;
    private ReservationManager reservationManager;
    private JPanel cabinPanel;
    private Image bgImage;
 
    public SeatSelectionPanel(MainFrame frame, Flight flight, ReservationManager rm) {
        this.frame = frame;
        this.flight = flight;
        this.reservationManager = rm;
 
        try {
            bgImage = ImageIO.read(new File("arka_plan.png"));
        } catch (Exception e) {
            System.out.println("FOTOĞRAF BULUNAMADI! 'arka_plan.png' dosyasını ana klasöre at.");
        }
 
        setLayout(new BorderLayout());
        setOpaque(false);
 
        // Bilgi Etiketi
        JLabel info = new JLabel("Uçuş: " + flight.getFlightNum() + " | Koltuk Seçimi", SwingConstants.CENTER);
        info.setFont(new Font("Arial", Font.BOLD, 18));
        info.setForeground(Color.BLACK);
        info.setPreferredSize(new Dimension(0, 80));
        add(info, BorderLayout.NORTH);
 
        cabinPanel = new JPanel(new GridLayout(30, 7, 5, 5));
        cabinPanel.setOpaque(false);
        renderSeats();
 
        JScrollPane scroll = new JScrollPane(cabinPanel);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);
 
        JButton btnBack = new JButton("<< Geri Dön");
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.addActionListener(e -> frame.showScreen(MainFrame.USER_KEY));
        add(btnBack, BorderLayout.SOUTH);
    }
 
    public void refreshSeats() {
        Flight currentFlight = frame.getFlightManager().getFlightByNumber(flight.getFlightNum());
        if (currentFlight != null) {
            this.flight = currentFlight;
        }
        renderSeats();
    }
 
    private void renderSeats() {
        Flight updatedFlight = frame.getFlightManager().getFlightByNumber(this.flight.getFlightNum());
        if (updatedFlight != null) {
            this.flight = updatedFlight;
        }
     
        cabinPanel.removeAll();
        Seat[][] matrix = flight.getPlane().getSeatMatrix();
 
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 7; j++) {
                if (j == 3) {
                    JLabel l = new JLabel((i + 1) + "", SwingConstants.CENTER);
                    l.setForeground(Color.YELLOW);
                    l.setFont(new Font("Arial", Font.BOLD, 12));
                    cabinPanel.add(l);
                } else {
                    int col = (j < 3) ? j : j - 1;
                    Seat s = matrix[i][col];
                    JButton b = new JButton(s.getSeatNum());
                    b.setFont(new Font("Arial", Font.PLAIN, 10));
 
                    if (s.isReserveStatus()) {
                        b.setBackground(Color.RED);
                        b.setEnabled(false);
                    } else {
                        b.setBackground(s.getType() == SeatClass.BUSINESS ? Color.ORANGE : Color.GREEN);
                        b.setEnabled(true);
                        for(var al : b.getActionListeners()) b.removeActionListener(al);
                        b.addActionListener(e -> processReservation(s));
                    }
                    cabinPanel.add(b);
                }
            }
        }
        cabinPanel.revalidate();
        cabinPanel.repaint();
    }
 
    private void processReservation(Seat seat) {
        String weightInput = JOptionPane.showInputDialog(this,
                seat.getSeatNum() + " nolu koltuk için bagaj kilonuzu giriniz (kg):",
                "Bagaj Bilgisi", JOptionPane.QUESTION_MESSAGE);
 
        if (weightInput == null) return;
        try {
            double weight = Double.parseDouble(weightInput);
            double finalPrice = CalculatePrice.calculate(seat, new Baggage(weight));
 
            String message = String.format( "Class: " +seat.getType() + "\nKilogram: " + weight + "\nFiyat: %.2f TL\nOnaylıyor musunuz?", finalPrice);
            int confirm = JOptionPane.showConfirmDialog(this, message, "Bilet Satın Al", JOptionPane.YES_NO_OPTION);
 
            if (confirm == JOptionPane.YES_OPTION) {
                User currentUser = frame.getLoggedInUser();
                if (currentUser instanceof Passenger) {
                    seat.setBaggageWeight(weight);
                    seat.setFinalPaidPrice(finalPrice);
                    seat.setOwnerID(currentUser.getId());
                    Reservation res = reservationManager.makeReservation((Passenger) currentUser, flight, seat);
                    if (res != null) {
                        DataManager.saveFlights(frame.getFlightManager().getFlights());
                        DataManager.saveReservations(reservationManager.getReservations());
                        renderSeats();
                        JOptionPane.showMessageDialog(this, "İyi Uçuşlar Taklacı!");
                    }
                }
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Hata: Sayı girin!");
        }
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.8f));
            g2d.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            g2d.dispose();
        }
    }

	public void setFlight(Flight f) {
		Flight updated = frame.getFlightManager().getFlightByNumber(f.getFlightNum());
	    this.flight = (updated != null) ? updated : f;
	    renderSeats(); 	}
} 