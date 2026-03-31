
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class ProjectLauncher {

    JFrame frame;

    public ProjectLauncher() {
        frame = new JFrame("Java Project Launcher");
        frame.setSize(500, 600);
        frame.setLayout(new GridLayout(0, 1, 10, 10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add buttons for each project
        addButton("Calculator", e -> Calculator.main(null));
        addButton("Digital Clock", e -> DigitalClock.main(null));
        addButton("Analog Clock", e -> A_Clock.main(null));
        addButton("Image Viewer", e -> Img_Viewer.main(null));
        addButton("Login Screen", e -> LoginScreen.main(null));
        addButton("MCQ App", e -> MCQ_App.main(null));
        addButton("Number Guessing Game", e -> NumberGuessingGame.main(null));
        addButton("Pizza Delivery", e -> Pizza_delivery.main(null));
        addButton("Notepad", e -> SimpleNotepad.main(null));
        addButton("Stopwatch", e -> StopwatchApp.main(null));
        addButton("Temperature Converter", e -> TemperatureConverter.main(null));
        addButton("Tic Tac Toe", e -> Tictactoe.main(null));
        addButton("Todo App", e -> TodoApp.main(null));
        addButton("Contact Book", e -> CntactBook.main(null));
        addButton("Currency Converter", e -> Curr_Conv.main(null));

        frame.setVisible(true);
    }

    private void addButton(String title, ActionListener action) {
        JButton btn = new JButton(title);
        btn.setFont(new Font("Arial", Font.BOLD, 16));
        btn.addActionListener(action);
        frame.add(btn);
    }

    public static void main(String[] args) {
        new ProjectLauncher();
    }
}
