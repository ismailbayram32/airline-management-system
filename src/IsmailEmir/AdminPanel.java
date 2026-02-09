package IsmailEmir;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
 
public class AdminPanel extends JPanel {
	private MainFrame frame;
    private FlightManager fm;
    private UserManager um;
    private ReservationManager rm;
 
    // Simülasyon Bileşenleri
    private Flight simFlight;
    private JPanel gridPanel;
    private JLabel lblSimStatus;
    private JCheckBox chkSync;
 
    public AdminPanel(MainFrame frame, FlightManager fm, UserManager um, ReservationManager rm) {
        this.frame = frame;
        this.fm = fm;
        this.um = um;
        this.rm = rm;
        setupSimulationFlight(); //
 
        setLayout(new BorderLayout());
 
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Uçuş Yönetimi", createFlightPanel());
        tabs.addTab("Personel Yönetimi", createStaffPanel());
        tabs.addTab("Simülasyon", createSimulationPanel());
        tabs.addTab("Senaryo 2: Raporlar", createReportPanel());
        tabs.addChangeListener(e -> {
            if (tabs.getSelectedIndex() == 2) {
                initializeEmptyGrid();
                lblSimStatus.setText("Sanal (TK-SIM) Hazır!");
                lblSimStatus.setForeground(Color.BLUE);
            }
        });
 
        add(tabs, BorderLayout.CENTER);
 
        JButton btnLogout = new JButton("Güvenli Çıkış");
        btnLogout.addActionListener(e -> frame.showScreen(MainFrame.LOGIN_KEY));
        add(btnLogout, BorderLayout.SOUTH);
    }
 
    // Simülasyon için statik uçak oluşturma
    private void setupSimulationFlight() {
        Seat[][] matrix = new Seat[30][6];
        for(int i=0; i<30; i++) {
            for(int j=0; j<6; j++) {
                String sNum = (i+1) + "" + (char)('A'+j);
                matrix[i][j] = new Seat(sNum, SeatClass.ECONOMY, 500, false);
            }
        }
        Plane simPlane = new Plane("SIM-737", "Sandbox-Model", 180, matrix);
        Route simRoute = new Route("Sanal-Kalkış", "Sanal-Varış", 1000);
        this.simFlight = new Flight("TK-SIM", "2026-01-01", "00:00", "0h", simPlane, simRoute);
    }
 
    // Simülasyon sekmesi
    private JPanel createSimulationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        controlPanel.setBorder(BorderFactory.createTitledBorder("Simülasyon Kontrolleri"));
 
        chkSync = new JCheckBox("Synchronized");
        JButton btnStart = new JButton("Simülasyonu Başlat");
        JButton btnReset = new JButton("Sıfırla");
 
        controlPanel.add(new JLabel("Uçuş: TK-SIM | "));
        controlPanel.add(chkSync);
        controlPanel.add(btnStart);
        controlPanel.add(btnReset);
 
        gridPanel = new JPanel(new GridLayout(30, 6, 2, 2));
        gridPanel.setBackground(Color.DARK_GRAY);
        initializeEmptyGrid();
 
        lblSimStatus = new JLabel("Dolu Koltuk: 0 / 180", SwingConstants.CENTER);
        lblSimStatus.setFont(new Font("Arial", Font.BOLD, 14));
 
        btnStart.addActionListener(e -> {
            resetSimSeats();
            initializeEmptyGrid();
            rm.startSimulation(simFlight, chkSync.isSelected(), () -> {
                SwingUtilities.invokeLater(() -> refreshSimulationGrid(simFlight));
            });
        });
 
        btnReset.addActionListener(e -> {
            resetSimSeats();
            initializeEmptyGrid();
            lblSimStatus.setText("Simülasyon Sıfırlandı.");
            lblSimStatus.setForeground(Color.BLACK);
        });
 
        panel.add(controlPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(gridPanel), BorderLayout.CENTER);
        panel.add(lblSimStatus, BorderLayout.SOUTH);
 
        return panel;
    }
 
    private void resetSimSeats() {
        for (Seat[] row : simFlight.getPlane().getSeatMatrix()) {
            for (Seat s : row) {
                s.setReserveStatus(false);
                s.setOwnerID(null);
            }
        }
    }
 
    private void initializeEmptyGrid() {
        gridPanel.removeAll();
        for (int i = 0; i < 180; i++) {
            JLabel lbl = new JLabel();
            lbl.setOpaque(true);
            lbl.setBackground(Color.GREEN);
            lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            gridPanel.add(lbl);
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }
 
    private void refreshSimulationGrid(Flight f) {
        Seat[][] matrix = f.getPlane().getSeatMatrix();
        int occupied = 0;
        int index = 0;
        for (int r = 0; r < 30; r++) {
            for (int c = 0; c < 6; c++) {
                JLabel lbl = (JLabel) gridPanel.getComponent(index++);
                if (matrix[r][c].isReserveStatus()) {
                    lbl.setBackground(Color.RED);
                    occupied++;
                } else {
                    lbl.setBackground(Color.GREEN);
                }
            }
        }
        lblSimStatus.setText("TK-SIM Sonucu - Dolu Koltuk: " + occupied + " / 180");
        if (chkSync.isSelected() && occupied != 90) {
            lblSimStatus.setForeground(Color.RED);
        } else {
            lblSimStatus.setForeground(new Color(0, 100, 0));
        }
    }
 
    //Personel yönetim sekmesi
    private JPanel createStaffPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Yeni Personel Kaydı"));
     
        JTextField txtID = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtSurname = new JTextField();
        JTextField txtPass = new JTextField();
     
        inputPanel.add(new JLabel("ID:")); inputPanel.add(txtID);
        inputPanel.add(new JLabel("Ad:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("Soyad:")); inputPanel.add(txtSurname);
        inputPanel.add(new JLabel("Şifre:")); inputPanel.add(txtPass);
     
        String[] columns = {"Personel ID", "Ad", "Soyad", "Yetki"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnAdd = new JButton("Personeli Ekle");
        JButton btnDelete = new JButton("Seçili Personeli Sil");

        btnDelete.setForeground(Color.RED);
        btnAdd.setForeground(new Color(0, 100, 0));
     
        btnAdd.addActionListener(e -> {
            if(!txtID.getText().isEmpty() && !txtName.getText().isEmpty()) {
                Admin newAdmin = new Admin(
                    txtID.getText(), 
                    txtName.getText(), 
                    txtSurname.getText(), 
                    txtPass.getText()
                );
                um.addUser(newAdmin);
                refreshStaffTable(model);
                clearFields(txtID, txtName, txtSurname, txtPass);
                JOptionPane.showMessageDialog(this, "Yeni personel başarıyla eklendi!");
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen en az ID ve İsim alanlarını doldurun!");
            }
        });
     
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                String targetID = model.getValueAt(row, 0).toString();
                int confirm = JOptionPane.showConfirmDialog(this, 
                    targetID + " ID'li personeli silmek istediğinize emin misiniz?", 
                    "Personel Silme Onayı", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    um.deleteUser(targetID);
                    refreshStaffTable(model);
                    JOptionPane.showMessageDialog(this, "Personel sistemden kaldırıldı.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Lütfen silmek istediğiniz personeli tablodan seçin!");
            }
        });
     
        btnPanel.add(btnAdd);
        btnPanel.add(btnDelete);
     
        panel.add(inputPanel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
     
        refreshStaffTable(model);
        return panel;
    }
 
    private void refreshStaffTable(DefaultTableModel m) {
        m.setRowCount(0);
        for (User u : um.getUsers()) {
            if (u instanceof Admin) {
                m.addRow(new Object[]{u.getId(), u.getName(), u.getSurname(), "Staff/Admin"});
            }
        }
    }

    //Uçuş yönetimi sekmesi
    private JPanel createFlightPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
     
        JPanel formPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder("Uçuş Bilgileri ve Teknik Detaylar"));
     
        JTextField txtFNum = new JTextField(); JTextField txtDate = new JTextField();
        JTextField txtHour = new JTextField(); JTextField txtDur = new JTextField();
        JTextField txtFrom = new JTextField(); JTextField txtTo = new JTextField();
        JTextField txtDist = new JTextField(); 
        JTextField txtPID = new JTextField(); JTextField txtPModel = new JTextField("Boeing 737");
        JTextField txtCap = new JTextField("180");
     
        formPanel.add(new JLabel("Uçuş No:")); formPanel.add(txtFNum);
        formPanel.add(new JLabel("Tarih:")); formPanel.add(txtDate);
        formPanel.add(new JLabel("Saat:")); formPanel.add(txtHour);
        formPanel.add(new JLabel("Süre:")); formPanel.add(txtDur);
        formPanel.add(new JLabel("Kalkış:")); formPanel.add(txtFrom);
        formPanel.add(new JLabel("Varış:")); formPanel.add(txtTo);
        formPanel.add(new JLabel("Mesafe (km):")); formPanel.add(txtDist);
        formPanel.add(new JLabel("Uçak ID:")); formPanel.add(txtPID);
        formPanel.add(new JLabel("Model:")); formPanel.add(txtPModel);
        formPanel.add(new JLabel("Kapasite:")); formPanel.add(txtCap);
     
        String[] columns = {"No", "Rota", "Tarih", "Saat", "Uçak"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                Flight f = fm.getFlightByNumber(model.getValueAt(row, 0).toString());
                if (f != null) {
                    txtFNum.setText(f.getFlightNum());
                    txtDate.setText(f.getDate());
                    txtHour.setText(f.getHour());
                    txtDur.setText(f.getDuration());
                    txtFrom.setText(f.getRoute().getDepartureCity());
                    txtTo.setText(f.getRoute().getArrivalCity());
                }
            }
        });
     
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JButton btnAdd = new JButton("Yeni Uçuş Ekle");
        JButton btnUpdate = new JButton("Uçuşu Güncelle");
        JButton btnDelete = new JButton("Seçili Uçuşu Sil");
     
        btnAdd.addActionListener(e -> {
            try {
                Route r = new Route(txtFrom.getText(), txtTo.getText(), Double.parseDouble(txtDist.getText()));
                Seat[][] matrix = new Seat[30][6];
                for(int i=0; i<30; i++) {
                    for(int j=0; j<6; j++) {
                        String sNum = (i+1) + "" + (char)('A'+j);
                        SeatClass sType = (i < 5) ? SeatClass.BUSINESS : SeatClass.ECONOMY;
                        matrix[i][j] = new Seat(sNum, sType, 500, false);
                    }
                }
                Plane p = new Plane(txtPID.getText(), txtPModel.getText(), Integer.parseInt(txtCap.getText()), matrix);
                Flight f = new Flight(txtFNum.getText(), txtDate.getText(), txtHour.getText(), txtDur.getText(), p, r);
                fm.createFlight(f);
                DataManager.saveFlights(fm.getFlights());
                refreshFlights(model);
                clearFields(txtFNum, txtDate, txtHour, txtDur, txtFrom, txtTo, txtDist, txtPID);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Hata: Sayısal alanları kontrol et!");
            }
        });
     
        btnUpdate.addActionListener(e -> {
            Flight f = fm.getFlightByNumber(txtFNum.getText());
            if (f != null) {
                f.setHour(txtHour.getText());
                f.setDate(txtDate.getText());
                DataManager.saveFlights(fm.getFlights());
                refreshFlights(model);
                JOptionPane.showMessageDialog(this, "Uçuş başarıyla güncellendi!");
            }
        });
     
        btnDelete.addActionListener(e -> {
            fm.deleteFlight(txtFNum.getText());
            DataManager.saveFlights(fm.getFlights());
            refreshFlights(model);
        });
     
        btnPanel.add(btnAdd); btnPanel.add(btnUpdate); btnPanel.add(btnDelete);
        mainPanel.add(formPanel, BorderLayout.NORTH);
        mainPanel.add(new JScrollPane(table), BorderLayout.CENTER);
        mainPanel.add(btnPanel, BorderLayout.SOUTH);
        refreshFlights(model);
        return mainPanel;
    }
    
    private void refreshFlights(DefaultTableModel model) {
        model.setRowCount(0); 
        for (Flight f : fm.getFlights()) {
            model.addRow(new Object[]{
                f.getFlightNum(),
                f.getRoute().getDepartureCity() + " -> " + f.getRoute().getArrivalCity(),
                f.getDate(),
                f.getHour(),
                f.getPlane().getPlaneModel()
            });
        }
    }
    
    private void clearFields(JTextField... fields) {
        for (JTextField field : fields) {
            field.setText("");
        }
    }
    
    //Senaryo 2'deki asenkron rapor oluşturmayı yapan sekme
    private JPanel createReportPanel() {
        JPanel panel = new JPanel(new BorderLayout(20, 20));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
     
        JButton btnGenerateReport = new JButton("Tüm Uçuşların Doluluk Raporunu Oluştur");
        JTextArea txtReportArea = new JTextArea("Rapor sonuçları burada görünecek...");
        txtReportArea.setEditable(false);
        txtReportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JLabel lblStatus = new JLabel("Durum: Hazır", SwingConstants.CENTER);
     
        btnGenerateReport.addActionListener(e -> {
            btnGenerateReport.setEnabled(false);
            lblStatus.setText("Lütfen bekleyin: Rapor Hazırlanıyor...");
            txtReportArea.setText("Veriler analiz ediliyor, lütfen pencereyi kapatmayın...");
     
            new Thread(() -> {
                try {
                    Thread.sleep(3000);
     
                    StringBuilder report = new StringBuilder();
                    report.append(" DOLULUK RAPORU\n\n");
                    double totalOccupancy = 0;
                    int flightCount = fm.getFlights().size();
     
                    for (Flight f : fm.getFlights()) {
                        int occupied = 180 - f.getPlane().getEmptySeatsCount();
                        double rate = (occupied / 180.0) * 100;
                        totalOccupancy += rate;
                        report.append(String.format("Uçuş: %s (%s -> %s)\n", 
                            f.getFlightNum(), f.getRoute().getDepartureCity(), f.getRoute().getArrivalCity()));
                        report.append(String.format("Doluluk: %% %.2f (Dolu Koltuk: %d)\n", rate, occupied));
                        report.append("-------------------------------------------\n");
                    }
     
                    double avgOccupancy = flightCount > 0 ? totalOccupancy / flightCount : 0;
                    report.append(String.format("\nGENEL ORTALAMA DOLULUK: %% %.2f", avgOccupancy));
     
                    final String finalReport = report.toString();
                    SwingUtilities.invokeLater(() -> {
                        txtReportArea.setText(finalReport);
                        lblStatus.setText("Durum: Rapor Başarıyla Tamamlandı.");
                        btnGenerateReport.setEnabled(true);
                        JOptionPane.showMessageDialog(this, "Rapor başarıyla oluşturuldu!");
                    });
     
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
        });
     
        panel.add(btnGenerateReport, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtReportArea), BorderLayout.CENTER);
        panel.add(lblStatus, BorderLayout.SOUTH);
     
        return panel;
    }
}  