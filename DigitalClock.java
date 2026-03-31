import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock extends JFrame {

    JLabel clockLabel;

    DigitalClock() {
        setTitle("Digital Clock");
        setSize(300, 150);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create label
        clockLabel = new JLabel();
        clockLabel.setFont(new Font("Arial", Font.BOLD, 30));
        clockLabel.setForeground(Color.BLUE);

        add(clockLabel);

        // Timer updates every second (1000 ms)
        Timer timer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                updateClock();
            }
        });

        timer.start();

        setLocationRelativeTo(null); // Center window
        setVisible(true);
    }

    // Method to update time
    void updateClock() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
        String time = sdf.format(new Date());
        clockLabel.setText(time);
    }

    public static void main(String[] args) {
        new DigitalClock();
    }
}