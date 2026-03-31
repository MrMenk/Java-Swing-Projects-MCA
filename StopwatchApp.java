
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StopwatchApp extends JFrame implements ActionListener {

    JLabel timeLabel;
    JButton startButton, stopButton, resetButton, lapButton;
    DefaultListModel<String> lapModel;
    JList<String> lapList;

    Timer timer;
    long startTime = 0;
    long elapsedTime = 0;
    boolean running = false;

    public StopwatchApp() {
        setTitle("Stopwatch");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Time display
        timeLabel = new JLabel("00:00:00", JLabel.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 30));

        // Buttons
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        resetButton = new JButton("Reset");
        lapButton = new JButton("Lap");

        startButton.addActionListener(this);
        stopButton.addActionListener(this);
        resetButton.addActionListener(this);
        lapButton.addActionListener(this);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(lapButton);

        // Lap list
        lapModel = new DefaultListModel<>();
        lapList = new JList<>(lapModel);
        JScrollPane scrollPane = new JScrollPane(lapList);

        // Timer updates every 100ms
        timer = new Timer(100, e -> updateTime());

        setLayout(new BorderLayout());
        add(timeLabel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void updateTime() {
        long currentTime = System.currentTimeMillis();
        long totalTime = elapsedTime + (running ? currentTime - startTime : 0);

        long seconds = (totalTime / 1000) % 60;
        long minutes = (totalTime / (1000 * 60)) % 60;
        long hours = (totalTime / (1000 * 60 * 60));

        timeLabel.setText(String.format("%02d:%02d:%02d", hours, minutes, seconds));
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == startButton) {
            if (!running) {
                startTime = System.currentTimeMillis();
                timer.start();
                running = true;
            }
        } else if (e.getSource() == stopButton) {
            if (running) {
                elapsedTime += System.currentTimeMillis() - startTime;
                timer.stop();
                running = false;
            }
        } else if (e.getSource() == resetButton) {
            timer.stop();
            running = false;
            startTime = 0;
            elapsedTime = 0;
            timeLabel.setText("00:00:00");
            lapModel.clear();
        } else if (e.getSource() == lapButton) {
            if (running) {
                lapModel.addElement(timeLabel.getText());
            }
        }
    }

    public static void main(String[] args) {
        new StopwatchApp();
    }
}
