import javax.swing.*;
import java.awt.*;

class BaseFrame extends JFrame {
    protected BackgroundPanel mainPanel;
    
    public BaseFrame(String title) {
        setTitle(title);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create background panel with default background
        mainPanel = new BackgroundPanel("bg.jpg");
        mainPanel.setLayout(null);
        setContentPane(mainPanel);
    }
    
    public BaseFrame(String title, String bgImagePath) {
        setTitle(title);
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Create background panel with specified background
        mainPanel = new BackgroundPanel(bgImagePath);
        mainPanel.setLayout(null);
        setContentPane(mainPanel);
    }
    
    // Method to add logo to any page
    protected void addLogo(int x, int y, int width, int height) {
        try {
            ImageIcon logoIcon = new ImageIcon("logo.png");
            Image scaledLogo = logoIcon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
            logoLabel.setBounds(x, y, width, height);
            mainPanel.add(logoLabel);
        } catch (Exception e) {
            // If logo not found, create text logo as fallback
            JLabel logoLabel = new JLabel("NITYO BAZAR");
            logoLabel.setFont(new Font("Arial", Font.BOLD, 24));
            logoLabel.setForeground(new Color(255, 215, 0)); // Gold color
            logoLabel.setBounds(x, y, width, height);
            mainPanel.add(logoLabel);
        }
    }
}