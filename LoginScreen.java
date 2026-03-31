
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class LoginScreen extends JFrame implements ActionListener {

    JTextField usernameField;
    JPasswordField passwordField;
    JButton loginButton;
    JLabel messageLabel;

    LoginScreen() {
        setTitle("Login Screen");
        setSize(350, 200);
        setLayout(new GridLayout(4, 2, 10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Username
        add(new JLabel("Username:"));
        usernameField = new JTextField();
        add(usernameField);

        // Password
        add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        add(passwordField);

        // Button
        loginButton = new JButton("Login");
        loginButton.addActionListener(this);
        add(loginButton);

        // Message
        messageLabel = new JLabel("");
        add(messageLabel);

        setLocationRelativeTo(null); // center screen
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        // Simple validation (hardcoded)
        if (username.equals("admin") && password.equals("1234")) {
            messageLabel.setText("Login Successful");
            messageLabel.setForeground(Color.GREEN);
        } else {
            messageLabel.setText("Invalid Credentials");
            messageLabel.setForeground(Color.RED);
        }
    }

    public static void main(String[] args) {
        new LoginScreen();
    }
}
