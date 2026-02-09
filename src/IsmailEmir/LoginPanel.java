package IsmailEmir;

import java.awt.*;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

public class LoginPanel extends JPanel {
    private MainFrame frame;
    private UserManager userManager;
    private JTextField txtID;
    private JPasswordField txtPass;
    private Image bgImage;
 
    public LoginPanel(MainFrame frame, UserManager um) {
        this.frame = frame;
        this.userManager = um;

        //Arkaplan resmi
        try {
            bgImage = ImageIO.read(new File("ana_sayfa.png"));
        } catch (IOException e) {
            System.err.println("Arka plan görseli (image_4.png) bulunamadı!");
        }

        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(12, 12, 12, 12);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        Font labelFont = new Font("Arial", Font.BOLD, 16);
        Color textColor = Color.WHITE;

        txtID = new JTextField(15);
        txtPass = new JPasswordField(15);
        
        JButton btnLogin = new JButton("Giriş Yap");
        btnLogin.setBackground(new Color(184, 134, 11));
        btnLogin.setForeground(Color.BLACK);
        btnLogin.setFocusPainted(false);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));

        JButton btnRegister = new JButton("Hesabın Yok mu? Kayıt Ol");
        btnRegister.setContentAreaFilled(true);
        btnRegister.setForeground(Color.BLACK);
        btnRegister.setBorder(BorderFactory.createLineBorder(Color.WHITE));

        JLabel lblID = new JLabel("Kullanıcı ID:");
        lblID.setFont(labelFont);
        lblID.setForeground(textColor);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        add(lblID, gbc);
        gbc.gridx = 1; 
        add(txtID, gbc);

        JLabel lblPass = new JLabel("Şifre:");
        lblPass.setFont(labelFont);
        lblPass.setForeground(textColor);
        gbc.gridx = 0; gbc.gridy = 1;
        add(lblPass, gbc);
        gbc.gridx = 1; 
        add(txtPass, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.insets = new Insets(30, 12, 10, 12);
        add(btnLogin, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(10, 12, 10, 12);
        add(btnRegister, gbc);

        btnRegister.addActionListener(e -> frame.showScreen("REGISTER"));

        btnLogin.addActionListener(e -> {
            String inputID = txtID.getText();
            String inputPass = new String(txtPass.getPassword());
            User loggedUser = userManager.checkLogin(inputID, inputPass);
 
            if (loggedUser != null) {
                frame.setLoggedInUser(loggedUser);
                if (loggedUser instanceof Admin) {
                    JOptionPane.showMessageDialog(this, "Hoş geldiniz " + loggedUser.getName());
                    frame.showScreen(MainFrame.ADMIN_KEY);
                } else {
                    JOptionPane.showMessageDialog(this, "Hoş geldiniz " + loggedUser.getName());
                    frame.showScreen(MainFrame.USER_KEY);
                }
            } else {
                JOptionPane.showMessageDialog(this, "Hatalı ID veya Şifre!", "Giriş Başarısız", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgImage != null) {
            g.drawImage(bgImage, 0, 0, getWidth(), getHeight(), this);
            g.setColor(new Color(0, 0, 0, 100));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}