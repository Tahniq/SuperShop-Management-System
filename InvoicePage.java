import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

class InvoicePage extends JFrame {

    public InvoicePage(DefaultListModel<String> cartModel){
        setTitle("Invoice - Nityo Bazar");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 14));

        StringBuilder sb = new StringBuilder();

        // Shop Name and Date/Time
        sb.append("            NITYO BAZAR\n");
        sb.append("        Supershop Management System\n");
        sb.append("----------------------------------------------\n");
        String date = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date());
        sb.append(String.format("Date/Time: %s\n", date));
        sb.append("----------------------------------------------\n");

        // Table Header
        sb.append(String.format("%-20s %-10s %-10s %-10s\n","Item","Price","Qty","Total"));
        sb.append("----------------------------------------------\n");

        // Items
        int grandTotal = 0;
        for(int i=0; i<cartModel.size(); i++){
            String[] parts = cartModel.get(i).split(" - ");
            String name = parts[0];
            int price = Integer.parseInt(parts[1].split(" x ")[0]);
            int qty = Integer.parseInt(parts[1].split(" x ")[1]);
            int total = price * qty;
            sb.append(String.format("%-20s %-10d %-10d %-10d\n", name, price, qty, total));
            grandTotal += total;
        }

        sb.append("----------------------------------------------\n");
        sb.append(String.format("%-20s %-10s %-10s %-10d\n", "", "", "Grand Total:", grandTotal));
        sb.append("----------------------------------------------\n");
        sb.append("       THANK YOU FOR SHOPPING WITH US!\n");

        area.setText(sb.toString());

        JScrollPane pane = new JScrollPane(area);
        add(pane, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(closeBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        closeBtn.addActionListener(e -> dispose());

        setVisible(true);
    }
}