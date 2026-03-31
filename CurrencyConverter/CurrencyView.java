import javax.swing.*;
import java.awt.*;

public class CurrencyView extends JFrame {

    JTextField inputField = new JTextField();
    JTextField resultField = new JTextField();

    JComboBox<String> fromCurrency;
    JComboBox<String> toCurrency;

    JButton convertButton = new JButton("Convert");

    String[] currencies = {"USD", "INR", "EUR", "GBP", "JPY"};

    public CurrencyView() {

        setTitle("Currency Converter");
        setSize(420, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(6, 2, 10, 10));

        Font font = new Font("Arial", Font.BOLD, 14);

        getContentPane().setBackground(new Color(245, 245, 245));

        inputField.setFont(font);
        resultField.setFont(font);
        resultField.setEditable(false);

        convertButton.setFont(font);
        convertButton.setBackground(Color.BLACK);
        convertButton.setForeground(Color.WHITE);

        fromCurrency = new JComboBox<>(currencies);
        toCurrency = new JComboBox<>(currencies);

        add(new JLabel("Enter Amount:"));
        add(inputField);

        add(new JLabel("From:"));
        add(fromCurrency);

        add(new JLabel("To:"));
        add(toCurrency);

        add(convertButton);

        add(new JLabel("Result:"));
        add(resultField);

        setVisible(true);
    }
}