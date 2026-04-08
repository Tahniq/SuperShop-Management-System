import javax.swing.*;
import java.awt.*;

class Dashboard extends BaseFrame {

    public Dashboard() {
        super("Dashboard", "bg.jpg");
        
        // Add Logo
        addLogo(300, 20, 200, 80);
        
        // Create title label
        JLabel titleLabel = new JLabel("Welcome to Nityo Bazar");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 215, 0));
        titleLabel.setBounds(250, 120, 400, 50);
        mainPanel.add(titleLabel);
        
        JLabel subtitleLabel = new JLabel("Your Daily Fresh Marketplace");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(Color.BLACK);
        subtitleLabel.setBounds(300, 170, 250, 30);
        mainPanel.add(subtitleLabel);

        // Create styled buttons
        JButton productBtn = createStyledButton("Manage Products");
        productBtn.setBounds(250, 230, 300, 60);
        mainPanel.add(productBtn);

        JButton billingBtn = createStyledButton("Billing");
        billingBtn.setBounds(250, 310, 300, 60);
        mainPanel.add(billingBtn);

        JButton logoutBtn = createStyledButton("Logout");
        logoutBtn.setBounds(250, 390, 300, 60);
        mainPanel.add(logoutBtn);

        productBtn.addActionListener(e -> {
            dispose();
            new ProductPage();
        });

        billingBtn.addActionListener(e -> {
            dispose();
            new BillingPage();
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginPage();
        });

        setVisible(true);
    }
    
    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 18));
        button.setBackground(new Color(0, 150, 0));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        return button;
    }
}