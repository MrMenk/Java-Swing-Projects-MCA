
import java.awt.*;
import java.time.LocalTime;
import javax.swing.*;

public class A_Clock extends JPanel {

    public A_Clock() {
        Timer timer = new Timer(1000, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int width = getWidth();
        int height = getHeight();
        int radius = Math.min(width, height) / 2 - 20;

        int centerX = width / 2;
        int centerY = height / 2;

        // Draw clock circle
        g.setColor(Color.BLACK);
        g.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

        // Get current time
        LocalTime now = LocalTime.now();

        int hour = now.getHour() % 12;
        int minute = now.getMinute();
        int second = now.getSecond();

        // Angles
        double secondAngle = Math.toRadians(second * 6);
        double minuteAngle = Math.toRadians(minute * 6);
        double hourAngle = Math.toRadians((hour + minute / 60.0) * 30);

        // Draw hands
        drawHand(g, centerX, centerY, secondAngle, radius - 10, Color.RED);
        drawHand(g, centerX, centerY, minuteAngle, radius - 20, Color.BLUE);
        drawHand(g, centerX, centerY, hourAngle, radius - 40, Color.BLACK);

        // Draw center dot
        g.fillOval(centerX - 5, centerY - 5, 10, 10);
    }

    private void drawHand(Graphics g, int x, int y, double angle, int length, Color color) {
        int xEnd = (int) (x + length * Math.sin(angle));
        int yEnd = (int) (y - length * Math.cos(angle));

        g.setColor(color);
        g.drawLine(x, y, xEnd, yEnd);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Analog Clock");
        A_Clock clock = new A_Clock();

        frame.add(clock);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
