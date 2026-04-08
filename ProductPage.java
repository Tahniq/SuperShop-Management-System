import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

class ProductPage extends BaseFrame {

    DefaultListModel<String> model = new DefaultListModel<>();
    Map<String, Integer> stockMap = new LinkedHashMap<>();
    Map<String, Integer> priceMap = new LinkedHashMap<>();
    String fileName = "products.txt";

    public ProductPage() {
        super("Manage Products", "bg.jpg");
        
        // Adding Logo
        addLogo(300, 10, 150, 60);
        
        // Title
        JLabel titleLabel = new JLabel("Product Management");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(255, 215, 0));
        titleLabel.setBounds(300, 80, 250, 30);
        mainPanel.add(titleLabel);

        // Fixed products
        String[] products = {"Biscuit", "Water", "Shemai", "Chips", "Chocolate",
                             "Juice", "Milk", "Bread", "Rice", "Sugar", "Salt",
                             "Oil", "Eggs", "Tea", "Coffee", "Soap", "Toothpaste"};

        int[] prices = {15, 10, 50, 20, 30, 25, 35, 40, 60, 50, 10, 90, 12, 60, 80, 25, 35};
        int[] quantities = {50,100,30,40,60,50,45,70,80,90,100,60,75,55,40,80,65};

        // Load stock from file or initialize
        File f = new File(fileName);
        if(f.exists()) {
            loadStock();
        } else {
            for(int i=0;i<products.length;i++){
                stockMap.put(products[i], quantities[i]);
                priceMap.put(products[i], prices[i]);
            }
            saveStock();
        }

        // Create a semi-transparent panel for product list
        JPanel listPanel = new JPanel();
        listPanel.setBounds(50, 120, 700, 380);
        listPanel.setBackground(new Color(255, 255, 255, 200));
        listPanel.setLayout(null);
        listPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        mainPanel.add(listPanel);

        // Labels
        JLabel nameLabel = new JLabel("Item");
        nameLabel.setBounds(50, 10, 150, 25);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        listPanel.add(nameLabel);

        JLabel priceLabel = new JLabel("Price (TK)");
        priceLabel.setBounds(250, 10, 100, 25);
        priceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        listPanel.add(priceLabel);

        JLabel quantityLabel = new JLabel("Quantity");
        quantityLabel.setBounds(450, 10, 100, 25);
        quantityLabel.setFont(new Font("Arial", Font.BOLD, 14));
        listPanel.add(quantityLabel);

        // List for products with Scrollbar
        JList<String> list = new JList<>(model);
        list.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane pane = new JScrollPane(list);
        pane.setBounds(20, 45, 660, 260);
        listPanel.add(pane);

        // Colorful buttons
        JButton addQtyBtn = createActionButton("+ Add Quantity", new Color(0, 150, 0));
        addQtyBtn.setBounds(100, 325, 140, 35);
        listPanel.add(addQtyBtn);

        JButton delQtyBtn = createActionButton("- Reduce Quantity", new Color(255, 100, 0));
        delQtyBtn.setBounds(270, 325, 150, 35);
        listPanel.add(delQtyBtn);

        JButton backBtn = createActionButton("← Back", new Color(100, 100, 100));
        backBtn.setBounds(470, 325, 100, 35);
        listPanel.add(backBtn);

        refreshList();

        // Add quantity - FIXED name extraction
        addQtyBtn.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if(selected != null) {
                // Extract product name (everything before the first " - ")
                String name = selected.split(" - ")[0].trim();
                
                String qtyStr = JOptionPane.showInputDialog(this, "Enter quantity to add for " + name + ":");
                try{
                    if(qtyStr == null) return; // User cancelled
                    int q = Integer.parseInt(qtyStr.trim());
                    if(q <= 0) {
                        JOptionPane.showMessageDialog(this, "Quantity must be greater than 0!");
                        return;
                    }
                    int currentQty = stockMap.get(name);
                    stockMap.put(name, currentQty + q);
                    refreshList();
                    saveStock();
                    JOptionPane.showMessageDialog(this, "✓ Added " + q + " " + name + "\nNew stock: " + (currentQty + q));
                } catch(NumberFormatException ex) { 
                    JOptionPane.showMessageDialog(this, "Invalid input! Please enter a valid number."); 
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an item first!");
            }
        });

        // Reduce quantity - FIXED name extraction
        delQtyBtn.addActionListener(e -> {
            String selected = list.getSelectedValue();
            if(selected != null) {
                // Extract product name (everything before the first " - ")
                String name = selected.split(" - ")[0].trim();
                
                String qtyStr = JOptionPane.showInputDialog(this, "Enter quantity to reduce for " + name + ":");
                try{
                    if(qtyStr == null) return; // User cancelled
                    int q = Integer.parseInt(qtyStr.trim());
                    if(q <= 0) {
                        JOptionPane.showMessageDialog(this, "Quantity must be greater than 0!");
                        return;
                    }
                    int current = stockMap.get(name);
                    if(q > current) { 
                        JOptionPane.showMessageDialog(this, "Not enough stock! Current stock: " + current); 
                        return; 
                    }
                    stockMap.put(name, current - q);
                    refreshList();
                    saveStock();
                    JOptionPane.showMessageDialog(this, "✓ Reduced " + q + " " + name + "\nRemaining stock: " + (current - q));
                } catch(NumberFormatException ex) { 
                    JOptionPane.showMessageDialog(this, "Invalid input! Please enter a valid number."); 
                }
            } else {
                JOptionPane.showMessageDialog(this, "Please select an item first!");
            }
        });

        backBtn.addActionListener(e -> {
            dispose();
            new Dashboard();
        });

        setVisible(true);
    }
    
    private JButton createActionButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createLineBorder(bgColor.darker(), 1));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    void refreshList() {
        model.clear();
        for(String key: stockMap.keySet()) {
            // Simple format without extra spaces
            model.addElement(key + " - " + priceMap.get(key) + " TK - " + stockMap.get(key));
        }
    }

    void saveStock() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            for(String key: stockMap.keySet()){
                bw.write(key + "-" + priceMap.get(key) + "-" + stockMap.get(key));
                bw.newLine();
            }
            bw.close();
        } catch(Exception e) { e.printStackTrace(); }
    }

    void loadStock() {
        try{
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while((line=br.readLine())!=null){
                String[] parts = line.split("-");
                String name = parts[0];
                int price = Integer.parseInt(parts[1]);
                int qty = Integer.parseInt(parts[2]);
                priceMap.put(name, price);
                stockMap.put(name, qty);
            }
            br.close();
        } catch(Exception e){ e.printStackTrace(); }
    }
}