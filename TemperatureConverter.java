
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TemperatureConverter extends JFrame implements ActionListener {

    JTextField inputField, resultField;
    JComboBox<String> fromUnit, toUnit;
    JButton convertButton;

    public TemperatureConverter() {
        setTitle("Temperature Converter");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(5,
                2, 10, 10));

        add(new JLabel("Enter Value:"));
        inputField = new JTextField();
        add(inputField);

        add(new JLabel("From:"));
        fromUnit = new JComboBox<>(new String[]{"Celsius", "Fahrenheit", "Kelvin"});
        add(fromUnit);

        add(new JLabel("To:"));
        toUnit = new JComboBox<>(new String[]{"Celsius", "Fahrenheit", "Kelvin"});
        add(toUnit);

        convertButton = new JButton("Convert");
        convertButton.addActionListener(this);
        add(convertButton);

        add(new JLabel("Result:"));
        resultField = new JTextField();
        resultField.setEditable(false);
        add(resultField);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double input = Double.parseDouble(inputField.getText());
            String from = (String) fromUnit.getSelectedItem();
            String to = (String) toUnit.getSelectedItem();

            double celsius = 0;

            // Convert input to Celsius first (standardization)
            if (from.equals("Celsius")) {
                celsius = input;
            } else if (from.equals("Fahrenheit")) {
                celsius = (input - 32) * 5 / 9;
            } else if (from.equals("Kelvin")) {
                celsius = input - 273.15;
            }

            double result = 0;

            // Convert from Celsius to target unit
            if (to.equals("Celsius")) {
                result = celsius;
            } else if (to.equals("Fahrenheit")) {
                result = (celsius * 9 / 5) + 32;
            } else if (to.equals("Kelvin")) {
                result = celsius + 273.15;
            }

            resultField.setText(String.format("%.2f", result));

        } catch (NumberFormatException ex) {
            resultField.setText("Invalid Input");
        }
    }

    public static void main(String[] args) {
        new TemperatureConverter();
    }
}
