package IsmailEmir;

import javax.swing.*;
import java.awt.*;
 
public class SimulationPanel extends JPanel {
    private ReservationManager resManager;
    private Flight simulationFlight;
    private JPanel gridPanel;
    private JLabel lblOccupiedCount;
    private JCheckBox chkSync;
 
    public SimulationPanel(ReservationManager rm) {
        this.resManager = rm;
        setupMockFlight();
 
        setLayout(new BorderLayout(10, 10));
 
        JPanel top = new JPanel();
        chkSync = new JCheckBox("Synchronized");
        JButton btnStart = new JButton("Simülasyon Başlasın");
        btnStart.addActionListener(e -> startSim());
        top.add(new JLabel("Simülasyon Uçuşu: TK-SIM | "));
        top.add(chkSync); 
        top.add(btnStart);
        add(top, BorderLayout.NORTH);
 
        gridPanel = new JPanel(new GridLayout(30, 6, 2, 2));
        setupGrid();
        add(new JScrollPane(gridPanel), BorderLayout.CENTER);
 
        lblOccupiedCount = new JLabel("Dolu Koltuk Sayısı: 0 / 180", SwingConstants.CENTER);
        lblOccupiedCount.setFont(new Font("Arial", Font.BOLD, 14));
        add(lblOccupiedCount, BorderLayout.SOUTH);
    }
 
    private void setupMockFlight() {
        Seat[][] matrix = new Seat[30][6];
        for(int i = 0; i < 30; i++) {
            for(int j = 0; j < 6; j++) {
                String sNum = (i + 1) + "" + (char)('A' + j);
                matrix[i][j] = new Seat(sNum, SeatClass.ECONOMY, 500, false);
            }
        }
        Plane simPlane = new Plane("SIM-737", "Simulation-Model", 180, matrix);
        Route simRoute = new Route("Sanal-Kalkış", "Sanal-Varış", 1000);
        this.simulationFlight = new Flight("TK-SIM", "2026-01-01", "00:00", "0h", simPlane, simRoute);
    }
 
    private void setupGrid() {
        gridPanel.removeAll();
        for (int i = 0; i < 180; i++) {
            JLabel lbl = new JLabel("");
            lbl.setOpaque(true);
            lbl.setBackground(Color.GREEN);
            lbl.setBorder(BorderFactory.createLineBorder(Color.BLACK));
            gridPanel.add(lbl);
        }
        gridPanel.revalidate();
        gridPanel.repaint();
    }
 
    private void startSim() {
        for(Seat[] rows : simulationFlight.getPlane().getSeatMatrix()) {
            for(Seat s : rows) s.setReserveStatus(false);
        }
        setupGrid();
 
        resManager.startSimulation(simulationFlight, chkSync.isSelected(), this::updateUI);
    }
 
    public void updateUI() {
        Seat[][] matrix = simulationFlight.getPlane().getSeatMatrix();
        int occupied = 0;
        for (int i = 0; i < 180; i++) {
            int r = i / 6;
            int c = i % 6;
            if (matrix[r][c].isReserveStatus()) {
                gridPanel.getComponent(i).setBackground(Color.RED);
                occupied++;
            }
        }
        lblOccupiedCount.setText("Simülasyon Sonucu - Dolu Koltuk: " + occupied + " / 180 (Hedef: 90)");
    }
}