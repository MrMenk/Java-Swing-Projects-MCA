
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class NumberGuessingGame extends JFrame implements ActionListener {

    private int targetNumber;
    private int attempts;

    private JTextField inputField;
    private JLabel messageLabel;
    private JLabel attemptsLabel;
    private JButton guessButton;
    private JButton resetButton;

    public NumberGuessingGame() {
        setTitle("Number Guessing Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window

        setLayout(new GridLayout(5, 1, 10, 10));

        messageLabel = new JLabel("Guess a number between 1 and 100", JLabel.CENTER);
        attemptsLabel = new JLabel("Attempts: 0", JLabel.CENTER);

        inputField = new JTextField();
        inputField.setHorizontalAlignment(JTextField.CENTER);

        guessButton = new JButton("Guess");
        resetButton = new JButton("Reset");

        guessButton.addActionListener(this);
        resetButton.addActionListener(this);

        add(messageLabel);
        add(inputField);
        add(guessButton);
        add(attemptsLabel);
        add(resetButton);

        startNewGame();

        setVisible(true);
    }

    private void startNewGame() {
        Random rand = new Random();
        targetNumber = rand.nextInt(100) + 1;
        attempts = 0;
        attemptsLabel.setText("Attempts: 0");
        messageLabel.setText("Guess a number between 1 and 100");
        inputField.setText("");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == guessButton) {
            try {
                int guess = Integer.parseInt(inputField.getText());
                attempts++;

                if (guess < 1 || guess > 100) {
                    messageLabel.setText("Enter number between 1-100!");
                } else if (guess < targetNumber) {
                    messageLabel.setText("Too Low!");
                } else if (guess > targetNumber) {
                    messageLabel.setText("Too High!");
                } else {
                    messageLabel.setText("Correct! You guessed in " + attempts + " attempts.");
                }

                attemptsLabel.setText("Attempts: " + attempts);

            } catch (NumberFormatException ex) {
                messageLabel.setText("Invalid input! Enter a number.");
            }
        }

        if (e.getSource() == resetButton) {
            startNewGame();
        }
    }

    public static void main(String[] args) {
        new NumberGuessingGame();
    }
}
