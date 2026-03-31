
import java.awt.event.*;
import java.util.HashMap;

public class CurrencyController {

    CurrencyView CurrencyView;
    CurrencyModel CurrencyModel;

    HashMap<String, String> symbols;

    public CurrencyController(CurrencyView view, CurrencyModel model) {
        this.CurrencyView = view;
        this.CurrencyModel = model;

        symbols = new HashMap<>();
        symbols.put("USD", "$");
        symbols.put("INR", "₹");
        symbols.put("EUR", "€");
        symbols.put("GBP", "£");
        symbols.put("JPY", "¥");

        view.convertButton.addActionListener(new ConvertListener());
    }

    class ConvertListener implements ActionListener {

        public void actionPerformed(ActionEvent e) {

            try {
                String input = CurrencyView.inputField.getText();

                if (input.isEmpty()) {
                    CurrencyView.resultField.setText("Enter amount");
                    return;
                }

                double amount = Double.parseDouble(input);

                if (amount <= 0) {
                    CurrencyView.resultField.setText("Enter positive value");
                    return;
                }

                String from = (String) CurrencyView.fromCurrency.getSelectedItem();
                String to = (String) CurrencyView.toCurrency.getSelectedItem();

                double rate = CurrencyModel.getRate(from, to);

                if (rate == -1) {
                    CurrencyView.resultField.setText("API Error");
                    return;
                }

                double result = CurrencyModel.convert(amount, rate);

                CurrencyView.resultField.setText(
                        symbols.get(to) + " " + String.format("%.2f", result)
                );

            } catch (NumberFormatException ex) {
                CurrencyView.resultField.setText("Invalid Input");
            }
        }
    }
}
