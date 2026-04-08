import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.*;

class BillingPage extends BaseFrame {

    DefaultListModel<String> productModel = new DefaultListModel<>();
    DefaultListModel<String> cartModel = new DefaultListModel<>();
    Map<String, Integer> stockMap = new LinkedHashMap<>();
    Map<String, Integer> priceMap = new LinkedHashMap<>();
    String fileName = "products.txt";

    public BillingPage() {
        super("Billing", "bg.jpg");

        loadStock();
        
        // Add Logo
        addLogo(300, 10, 150, 60);
        
        // Title
        JLabel titleLabel = new JLabel("Billing Section");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(new Color(255, 215, 0));
        titleLabel.setBounds(330, 80, 200, 30);
        mainPanel.add(titleLabel);
        
        // Products Panel
        JPanel productPanel = new JPanel();
        productPanel.setBounds(30, 120, 340, 400);
        productPanel.setBackground(new Color(255, 255, 255, 200));
        productPanel.setLayout(null);
        productPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        mainPanel.add(productPanel);
        
        JLabel productLabel = new JLabel("Available Products");
        productLabel.setFont(new Font("Arial", Font.BOLD, 14));
        productLabel.setBounds(110, 10, 150, 20);
        productPanel.add(productLabel);
        
        // Product List
        JList<String> productList = new JList<>(productModel);
        productList.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane productPane = new JScrollPane(productList);
        productPane.setBounds(10, 40, 320, 320);
        productPanel.add(productPane);
        
        JButton addCartBtn = createActionButton("Add to Cart →", new Color(0, 150, 0));
        addCartBtn.setBounds(100, 370, 140, 25);
        productPanel.add(addCartBtn);
        
        // Cart Panel
        JPanel cartPanel = new JPanel();
        cartPanel.setBounds(420, 120, 340, 400);
        cartPanel.setBackground(new Color(255, 255, 255, 200));
        cartPanel.setLayout(null);
        cartPanel.setBorder(BorderFactory.createLineBorder(new Color(0, 100, 0), 2));
        mainPanel.add(cartPanel);
        
        JLabel cartLabel = new JLabel("Shopping Cart");
        cartLabel.setFont(new Font("Arial", Font.BOLD, 14));
        cartLabel.setBounds(120, 10, 120, 20);
        cartPanel.add(cartLabel);
        
        // Cart List
        JList<String> cartList = new JList<>(cartModel);
        cartList.setFont(new Font("Monospaced", Font.PLAIN, 11));
        JScrollPane cartPane = new JScrollPane(cartList);
        cartPane.setBounds(10, 40, 320, 280);
        cartPanel.add(cartPane);
        
        JButton calcBtn = createActionButton("Calculate Total", new Color(0, 100, 200));
        calcBtn.setBounds(20, 330, 130, 30);
        cartPanel.add(calcBtn);
        
        JLabel totalLabel = new JLabel("Total: 0 TK");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 14));
        totalLabel.setForeground(new Color(0, 100, 0));
        totalLabel.setBounds(160, 330, 170, 30);
        cartPanel.add(totalLabel);
        
        // Print Invoice Button - FIXED POSITION
        JButton printBtn = createActionButton("Print Invoice", new Color(255, 100, 0));
        printBtn.setBounds(100, 370, 140, 25);
        cartPanel.add(printBtn);
        
        // Back Button
        JButton backBtn = createActionButton("← Back", new Color(100, 100, 100));
        backBtn.setBounds(30, 530, 100, 30);
        mainPanel.add(backBtn);

        // Add to Cart Action
        addCartBtn.addActionListener(e -> {
            String selected = productList.getSelectedValue();
            if(selected != null){
                String name = selected.split(" - ")[0];
                int available = stockMap.get(name);
                String qtyStr = JOptionPane.showInputDialog(this,"Enter quantity:");
                try{
                    int qty = Integer.parseInt(qtyStr);
                    if(qty > available){
                        JOptionPane.showMessageDialog(this,"Not enough stock! Available: " + available);
                        return;
                    }
                    if(qty <= 0){
                        JOptionPane.showMessageDialog(this,"Quantity must be greater than 0!");
                        return;
                    }
                    stockMap.put(name, available - qty);
                    cartModel.addElement(name + " - " + priceMap.get(name) + " x " + qty);
                    refreshProductList();
                    saveStock();
                    JOptionPane.showMessageDialog(this, qty + " x " + name + " added to cart!");
                } catch(Exception ex){ 
                    JOptionPane.showMessageDialog(this,"Invalid input! Please enter a valid number.");
                }
            } else {
                JOptionPane.showMessageDialog(this,"Please select a product first!");
            }
        });

        // Calculate total Action
        calcBtn.addActionListener(e -> {
            if(cartModel.isEmpty()){
                JOptionPane.showMessageDialog(this,"Cart is empty!");
                totalLabel.setText("Total: 0 TK");
                return;
            }
            int total = 0;
            for(int i = 0; i < cartModel.size(); i++){
                String[] parts = cartModel.get(i).split(" - ");
                int price = Integer.parseInt(parts[1].split(" x ")[0]);
                int qty = Integer.parseInt(parts[1].split(" x ")[1]);
                total += price * qty;
            }
            totalLabel.setText("Total: " + total + " TK");
            JOptionPane.showMessageDialog(this, "Total amount: " + total + " TK");
        });

        // Print Invoice Action
        printBtn.addActionListener(e -> {
            if(cartModel.isEmpty()){
                JOptionPane.showMessageDialog(this,"Cart is empty! Please add items to cart first.");
                return;
            }
            new InvoicePage(cartModel);
        });

        // Back button Action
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

    void loadStock(){
        try{
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            productModel.clear();
            while((line = br.readLine()) != null){
                String[] parts = line.split("-");
                String name = parts[0];
                int price = Integer.parseInt(parts[1]);
                int qty = Integer.parseInt(parts[2]);
                stockMap.put(name, qty);
                priceMap.put(name, price);
                productModel.addElement(name + " - " + price + " TK - " + qty);
            }
            br.close();
        } catch(Exception e){ 
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading products: " + e.getMessage());
        }
    }

    void refreshProductList(){
        productModel.clear();
        for(String key: stockMap.keySet()){
            productModel.addElement(key + " - " + priceMap.get(key) + " TK - " + stockMap.get(key));
        }
    }

    void saveStock(){
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            for(String key: stockMap.keySet()){
                bw.write(key + "-" + priceMap.get(key) + "-" + stockMap.get(key));
                bw.newLine();
            }
            bw.close();
        } catch(Exception e){ 
            e.printStackTrace();
        }
    }
}