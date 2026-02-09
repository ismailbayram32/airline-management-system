package IsmailEmir;

import javax.imageio.ImageIO;
import javax.swing.*;

import java.awt.*;
import java.io.File;
import java.io.IOException;
 
public class RegisterPanel extends JPanel {
    private MainFrame frame;
    private UserManager userManager;
    private Image bgImage;
    public RegisterPanel(MainFrame frame, UserManager um) {
        this.frame = frame;
        this.userManager = um;
        try {
            bgImage = ImageIO.read(new File("register_background.png"));
        } catch (IOException e) {
            System.err.println("Arka plan görseli bulunamadı!");
        }
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Color textColor = Color.WHITE;
        
        JTextField txtID = new JTextField(15);
        JTextField txtName = new JTextField(15);
        JTextField txtSurname = new JTextField(15);
        JPasswordField txtPass = new JPasswordField(15);
        JTextField txtContact = new JTextField(15);
        
        JButton btnSave = new JButton("Kaydı Tamamla");
        btnSave.setBackground(new Color(184, 134, 11));
        btnSave.setForeground(Color.BLACK);
        btnSave.setFont(new Font("Arial", Font.BOLD, 14));
        
        JButton btnBack = new JButton("<< Giriş Ekranına Dön");
        btnBack.setContentAreaFilled(false);
        btnBack.setForeground(Color.WHITE);
        btnBack.setBorder(BorderFactory.createLineBorder(Color.WHITE));
        
        gbc.insets = new Insets(220, 12, 8, 12);
        addLabelAndField("TC No / ID:", txtID, gbc, 5, labelFont, textColor);
        gbc.insets = new Insets(8, 12, 8, 12); 
        
        addLabelAndField("Ad:", txtName, gbc, 6, labelFont, textColor);
        addLabelAndField("Soyad:", txtSurname, gbc, 7, labelFont, textColor);
        addLabelAndField("Şifre:", txtPass, gbc, 8, labelFont, textColor);
        addLabelAndField("Telefon:", txtContact, gbc, 9, labelFont, textColor);
        
        gbc.gridx = 0; gbc.gridy = 10; gbc.gridwidth = 2;
        gbc.insets = new Insets(25, 12, 10, 12);
        add(btnSave, gbc);
        
        gbc.gridy = 11;
        gbc.insets = new Insets(5, 12, 10, 12);
        add(btnBack, gbc);
        
        btnSave.addActionListener(e -> {
            String id = txtID.getText();
            String name = txtName.getText();
            String surname = txtSurname.getText();
            String pass = new String(txtPass.getPassword());
            if (id.isEmpty() || name.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurunuz!");
                return;
            }
            Passenger newPassenger = new Passenger(id, name, surname, pass, txtContact.getText());
            userManager.addUser(newPassenger);
            JOptionPane.showMessageDialog(this, "Kayıt Başarılı! Şimdi giriş yapabilirsin.");
            frame.showScreen(MainFrame.LOGIN_KEY);
        });
        btnBack.addActionListener(e -> frame.showScreen(MainFrame.LOGIN_KEY));
    }
    
    private void addLabelAndField(String labelText, JComponent field, GridBagConstraints gbc, int row, Font font, Color color) {
        JLabel label = new JLabel(labelText);
        label.setFont(font);
        label.setForeground(color);
        gbc.gridwidth = 1;
        gbc.gridy = row;
        gbc.gridx = 0;
        add(label, gbc);
        gbc.gridx = 1;
        add(field, gbc);
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            g.setColor(new Color(0, 0, 0, 130));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}