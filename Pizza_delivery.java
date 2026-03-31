
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Pizza_delivery extends JFrame implements ActionListener {

    JCheckBox pizza, burger, pasta, coke;
    JTextField qtyPizza, qtyBurger, qtyPasta, qtyCoke;
    JTextArea billArea;
    JButton generateBill, reset;

    // Prices
    int pricePizza = 200;
    int priceBurger = 120;
    int pricePasta = 150;
    int priceCoke = 50;

    public Pizza_delivery() {
        setTitle("Pizza Delivery Billing");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // Top Panel (Items)
        JPanel panel = new JPanel(new GridLayout(5, 3, 10, 10));

        panel.add(new JLabel("Item"));
        panel.add(new JLabel("Select"));
        panel.add(new JLabel("Quantity"));

        pizza = new JCheckBox("Pizza (200)");
        burger = new JCheckBox("Burger (120)");
        pasta = new JCheckBox("Pasta (150)");
        coke = new JCheckBox("Coke (50)");

        qtyPizza = new JTextField("0");
        qtyBurger = new JTextField("0");
        qtyPasta = new JTextField("0");
        qtyCoke = new JTextField("0");

        panel.add(new JLabel("Pizza"));
        panel.add(pizza);
        panel.add(qtyPizza);

        panel.add(new JLabel("Burger"));
        panel.add(burger);
        panel.add(qtyBurger);

        panel.add(new JLabel("Pasta"));
        panel.add(pasta);
        panel.add(qtyPasta);

        panel.add(new JLabel("Coke"));
        panel.add(coke);
        panel.add(qtyCoke);

        add(panel, BorderLayout.NORTH);

        // Center (Bill Area)
        billArea = new JTextArea();
        billArea.setEditable(false);
        add(new JScrollPane(billArea), BorderLayout.CENTER);

        // Bottom (Buttons)
        JPanel bottom = new JPanel();
        generateBill = new JButton("Generate Bill");
        reset = new JButton("Reset");

        generateBill.addActionListener(this);
        reset.addActionListener(this);

        bottom.add(generateBill);
        bottom.add(reset);

        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == generateBill) {
            billArea.setText("------ BILL ------\n");

            int total = 0;

            try {
                if (pizza.isSelected()) {
                    int qty = Integer.parseInt(qtyPizza.getText());
                    int cost = qty * pricePizza;
                    total += cost;
                    billArea.append("Pizza x " + qty + " = " + cost + "\n");
                }

                if (burger.isSelected()) {
                    int qty = Integer.parseInt(qtyBurger.getText());
                    int cost = qty * priceBurger;
                    total += cost;
                    billArea.append("Burger x " + qty + " = " + cost + "\n");
                }

                if (pasta.isSelected()) {
                    int qty = Integer.parseInt(qtyPasta.getText());
                    int cost = qty * pricePasta;
                    total += cost;
                    billArea.append("Pasta x " + qty + " = " + cost + "\n");
                }

                if (coke.isSelected()) {
                    int qty = Integer.parseInt(qtyCoke.getText());
                    int cost = qty * priceCoke;
                    total += cost;
                    billArea.append("Coke x " + qty + " = " + cost + "\n");
                }

                billArea.append("------------------\n");
                billArea.append("Total = " + total);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid quantity!");
            }
        } else if (e.getSource() == reset) {
            pizza.setSelected(false);
            burger.setSelected(false);
            pasta.setSelected(false);
            coke.setSelected(false);

            qtyPizza.setText("0");
            qtyBurger.setText("0");
            qtyPasta.setText("0");
            qtyCoke.setText("0");

            billArea.setText("");
        }
    }

    public static void main(String[] args) {
        new Pizza_delivery();
    }
}
