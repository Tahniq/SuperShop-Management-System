import javax.swing.*;
import java.awt.*;

class LoginPage extends BaseFrame {
    JTextField userField;
    JPasswordField passField;

    public LoginPage() {
        super("Login Page", "bg.jpg");
        
        // Add Logo
        addLogo(300, 50, 200, 100);
        
        // Create a semi-transparent panel for form
        JPanel formPanel = new JPanel();
        formPanel.setBounds(250, 180, 300, 280);
        formPanel.setBackground(new Color(255, 255, 255, 200));
        formPanel.setLayout(null);
        formPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        mainPanel.add(formPanel);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 100, 40);
        userLabel.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(userLabel);

        userField = new JTextField();
        userField.setBounds(130, 30, 140, 40);
        formPanel.add(userField);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 90, 100, 40);
        passLabel.setFont(new Font("Arial", Font.BOLD, 14));
        formPanel.add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(130, 90, 140, 40);
        formPanel.add(passField);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 160, 90, 40);
        loginBtn.setBackground(new Color(0, 150, 0));
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 14));
        loginBtn.setFocusPainted(false);
        loginBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(loginBtn);
        
        JButton devBtn = new JButton("Developer Info");
        devBtn.setBounds(155, 160, 120, 40);
        devBtn.setBackground(new Color(0, 100, 200));
        devBtn.setForeground(Color.WHITE);
        devBtn.setFont(new Font("Arial", Font.BOLD, 12));
        devBtn.setFocusPainted(false);
        devBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formPanel.add(devBtn);

        loginBtn.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if(user.equals("admin") && pass.equals("1234")) {
                dispose();
                new Dashboard();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid Login");
            }
        });
        
        devBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, 
                "Developer: Tahniq Rahman Tian\n\n" +
                "Role: Software Developer\n" +
                "Project: Nityo Bazar - Supershop Management System\n" +
                "© 2024 All Rights Reserved",
                "About Developer",
                JOptionPane.INFORMATION_MESSAGE);
        });

        setVisible(true);
    }
}