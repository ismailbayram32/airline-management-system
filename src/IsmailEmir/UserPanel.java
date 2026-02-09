package IsmailEmir;

import java.awt.*;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class UserPanel extends JPanel {
    private MainFrame frame;
    private FlightManager flightManager;
    private ReservationManager reservationManager;
    // UI Bileşenleri
    private JTable flightTable, resTable;
    private DefaultTableModel flightModel, resModel;
    private JTextField txtOrigin, txtDestination;
    private JLabel lblWelcome;
 
    public UserPanel(MainFrame frame, FlightManager fm, ReservationManager rm) {
        this.frame = frame;
        this.flightManager = fm;
        this.reservationManager = rm;
        setLayout(new BorderLayout());
 
        add(createHeader(), BorderLayout.NORTH);
 
        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Uçuş Ara & Bilet Al", createSearchPanel());
        tabbedPane.addTab("Rezervasyonlarım / İptal", createReservationPanel());
 
        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 1) {
                refreshMyReservations();
            }
        });
 
        add(tabbedPane, BorderLayout.CENTER);
    }
 
    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(41, 128, 185));
        header.setPreferredSize(new Dimension(0, 45));
        lblWelcome = new JLabel(" Hoş geldin!");
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 14));
        JButton btnLogout = new JButton("Çıkış Yap");
        btnLogout.addActionListener(e -> frame.showScreen(MainFrame.LOGIN_KEY));
        header.add(lblWelcome, BorderLayout.WEST);
        header.add(btnLogout, BorderLayout.EAST);
        return header;
    }
 
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
        JPanel searchBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        txtOrigin = new JTextField(12);
        txtDestination = new JTextField(12);
        JButton btnSearch = new JButton("Uçuş Bul");
        searchBar.add(new JLabel("Nereden:")); searchBar.add(txtOrigin);
        searchBar.add(new JLabel("Nereye:")); searchBar.add(txtDestination);
        searchBar.add(btnSearch);
 
        String[] cols = {"Uçuş No", "Kalkış", "Varış", "Tarih", "Saat"};
        flightModel = new DefaultTableModel(cols, 0);
        flightTable = new JTable(flightModel);
 
        JButton btnGoToSeats = new JButton("Koltuk Seçimine Git >>");
        btnGoToSeats.setFont(new Font("Arial", Font.BOLD, 13));
        btnGoToSeats.addActionListener(e -> {
            int row = flightTable.getSelectedRow();
            if (row != -1) {
                String fNum = flightModel.getValueAt(row, 0).toString();
                Flight f = flightManager.getFlightByNumber(fNum);
                if (f != null) frame.openSeatSelection(f);
            } else {
                JOptionPane.showMessageDialog(this, "Önce bir uçuş seçmelisiniz");
            }
        });
 
        btnSearch.addActionListener(e -> performSearch());
 
        panel.add(searchBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(flightTable), BorderLayout.CENTER);
        panel.add(btnGoToSeats, BorderLayout.SOUTH);
        return panel;
    }
 
    private JPanel createReservationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
 
        String[] cols = {"Bilet Kodu", "Uçuş No", "Güzergah", "Koltuk", "Bagaj", "Tutar", "Tarih"};
        resModel = new DefaultTableModel(cols, 0);
        resTable = new JTable(resModel);
 
        JButton btnCancel = new JButton("Seçili Bileti İptal Et");
        btnCancel.setBackground(new Color(192, 57, 43));
        btnCancel.setForeground(Color.WHITE);
        btnCancel.addActionListener(e -> {
            int row = resTable.getSelectedRow();
            if (row != -1) {
                handleCancellation(row);
            } else {
                JOptionPane.showMessageDialog(this, "İptal etmek için bir bilet seçmelisin!");
            }
        });
 
        panel.add(new JLabel("Mevcut Rezervasyonlarınız:", SwingConstants.CENTER), BorderLayout.NORTH);
        panel.add(new JScrollPane(resTable), BorderLayout.CENTER);
        panel.add(btnCancel, BorderLayout.SOUTH);
        return panel;
    }
 
    public void updateUserInfo() {
        User loggedUser = frame.getLoggedInUser();
        if (loggedUser != null) {
            lblWelcome.setText("  Kullanıcı: " + loggedUser.getName() + " " + loggedUser.getSurname());
        }
    }
 
    private void performSearch() {
        String origin = txtOrigin.getText().trim().toLowerCase();
        String dest = txtDestination.getText().trim().toLowerCase();
        flightModel.setRowCount(0);
 
        for (Flight f : flightManager.getFlights()) {
            boolean match = (origin.isEmpty() || f.getRoute().getDepartureCity().toLowerCase().contains(origin)) &&
                            (dest.isEmpty() || f.getRoute().getArrivalCity().toLowerCase().contains(dest));
            if (match) {
                flightModel.addRow(new Object[]{f.getFlightNum(), f.getRoute().getDepartureCity(),
                                                f.getRoute().getArrivalCity(), f.getDate(), f.getHour()});
            }
        }
    }
 
    public void refreshMyReservations() {
        resModel.setRowCount(0);
        User user = frame.getLoggedInUser();
        if (user == null) return;
 
        for (Reservation r : reservationManager.getReservations()) {
            if (r.getPassenger().getId().equals(user.getId())) {
                resModel.addRow(new Object[]{
                    r.getReservationCode(),
                    r.getFlight().getFlightNum(),
                    r.getFlight().getRoute().getDepartureCity() + "-" + r.getFlight().getRoute().getArrivalCity(),
                    r.getSeat().getSeatNum(),
                    r.getSeat().getBaggageWeight() + " kg",
                    r.getSeat().getFinalPaidPrice() + " TL",
                    r.getFlight().getDate()
                });
            }
        }
    }
 
    private void handleCancellation(int row) {
        String resCode = resModel.getValueAt(row, 0).toString();
        Object[] options = {"Evet", "Hayır"};
        int n = JOptionPane.showOptionDialog(this, 
                "Bu bileti iptal etmek istediğine emin misin?", 
                "Bilet İptal Onayı",
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE, 
                null, 
                options, 
                options[1]);
     
        if (n == JOptionPane.YES_OPTION) {
            reservationManager.cancelReservation(resCode, flightManager);
            refreshMyReservations();
        }
    }
 
    public void refreshTable(List<Flight> list) {
        flightModel.setRowCount(0);
        for (Flight f : list) {
            flightModel.addRow(new Object[]{f.getFlightNum(), f.getRoute().getDepartureCity(),
                                            f.getRoute().getArrivalCity(), f.getDate(), f.getHour()});
        }
    }
}