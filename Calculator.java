
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField textField;
    double num1, num2, result;
    char operator;

    Calculator() {
        setTitle("Modern Calculator");
        setSize(320, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Background color
        getContentPane().setBackground(new Color(30, 30, 30));

        // Display
        textField = new JTextField();
        textField.setFont(new Font("Segoe UI", Font.BOLD, 28));
        textField.setBackground(new Color(20, 20, 20));
        textField.setForeground(Color.WHITE);
        textField.setCaretColor(Color.WHITE);
        textField.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        textField.setHorizontalAlignment(JTextField.RIGHT);
        add(textField, BorderLayout.NORTH);

        // Buttons Panel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 4, 10, 10));
        panel.setBackground(new Color(30, 30, 30));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+",
            "C", "√", "", ""
        };

        for (String text : buttons) {
            if (text.equals("")) {
                panel.add(new JLabel());
                continue;
            }

            JButton btn = new JButton(text);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
            btn.setFocusPainted(false);

            // Style buttons
            if ("+-*/=".contains(text)) {
                btn.setBackground(new Color(255, 140, 0)); // orange operators
                btn.setForeground(Color.WHITE);
            } else if (text.equals("C")) {
                btn.setBackground(new Color(200, 50, 50)); // red clear
                btn.setForeground(Color.WHITE);
            } else if (text.equals("√")) {
                btn.setBackground(new Color(100, 100, 255)); // blue sqrt
                btn.setForeground(Color.WHITE);
            } else {
                btn.setBackground(new Color(60, 60, 60)); // number buttons
                btn.setForeground(Color.WHITE);
            }

            btn.setBorder(BorderFactory.createEmptyBorder());
            btn.addActionListener(this);
            panel.add(btn);
        }

        add(panel, BorderLayout.CENTER);

        setLocationRelativeTo(null);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        if ((command.charAt(0) >= '0' && command.charAt(0) <= '9') || command.equals(".")) {

            if (command.equals(".") && textField.getText().contains(".")) {
                return;
            }

            textField.setText(textField.getText() + command);
        } else if (command.equals("C")) {
            textField.setText("");
        } else if (command.equals("√")) {
            if (textField.getText().isEmpty()) {
                return;
            }

            double value = Double.parseDouble(textField.getText());
            result = Math.sqrt(value);
            textField.setText("" + result);
        } else if (command.equals("=")) {
            if (textField.getText().isEmpty()) {
                return;
            }

            num2 = Double.parseDouble(textField.getText());

            switch (operator) {
                case '+':
                    result = num1 + num2;
                    break;
                case '-':
                    result = num1 - num2;
                    break;
                case '*':
                    result = num1 * num2;
                    break;
                case '/':
                    if (num2 == 0) {
                        textField.setText("Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            textField.setText("" + result);
        } else {
            if (textField.getText().isEmpty()) {
                return;
            }

            num1 = Double.parseDouble(textField.getText());
            operator = command.charAt(0);
            textField.setText("");
        }
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
