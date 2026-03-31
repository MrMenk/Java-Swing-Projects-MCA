
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import javax.swing.*;

public class Tictactoe implements ActionListener {

    JFrame frame = new JFrame();
    JLabel label = new JLabel("Tic Tac Toe");
    JButton buttons[][] = new JButton[3][3];
    boolean playerXTurn = false;

    public Tictactoe() {
        frame.setTitle("Tic Tac Toe");
        frame.setSize(600, 600);
        frame.setLayout(new BorderLayout());
        frame.setLocation(100, 100);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.add(label, BorderLayout.NORTH);

        initComponents();

        frame.setVisible(true);
        initGame();
    }

    public void initComponents() {
        JPanel panel1 = new JPanel();
        panel1.setBackground(Color.BLACK);
        panel1.setLayout(new BorderLayout());
        label.setText("Tic Tac Toe");
        label.setFont(new Font(Font.SERIF, Font.ITALIC, 36));
        label.setForeground(Color.white);
        label.setHorizontalAlignment(JLabel.CENTER);
        panel1.add(label);
        frame.add(panel1, BorderLayout.NORTH);
        JPanel panel2 = new JPanel();
        panel2.setLayout(new GridLayout(3, 3));

        Font font = new Font(Font.SERIF, Font.ITALIC, 84);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton();
                buttons[i][j].setFont(font);
                buttons[i][j].setHorizontalAlignment(SwingConstants.CENTER);
                buttons[i][j].setVerticalAlignment(SwingConstants.CENTER);
                buttons[i][j].addActionListener(this);
                panel2.add(buttons[i][j]);
            }

        }
        frame.add(panel2);
    }

    public void calculateFirstTurn() {
        Random random = new Random();
        int num = random.nextInt(2);
        if (num == 0) {
            playerXTurn = true;
        } else {
            playerXTurn = false;

        }
    }

    public void initGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }

        calculateFirstTurn();

        label.setText("Tic Tac Toe ... Please wait");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();

        }

        if (playerXTurn) {
            label.setText("Player X Turn");
        } else {
            label.setText("Player 0 Turn");
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        String text = button.getText();

        if (!text.equals("")) {
            return;
        }

        if (playerXTurn) {
            button.setText("X");
        } else {
            button.setText("O");
        }
        playerXTurn = !playerXTurn;
        CheckWinner();
    }

    public void CheckWinner() {
        String winner = null;
// row
        for (int i = 0; i < 3; i++) {
            String s1 = buttons[i][0].getText();
            String s2 = buttons[i][1].getText();
            String s3 = buttons[i][2].getText();

            if (!s1.isEmpty() && s1.equals(s2) && s2.equals(s3)) {
                winner = s1;

            }

        }
// column
        for (int j = 0; j < 3; j++) {
            String s1 = buttons[0][j].getText();
            String s2 = buttons[1][j].getText();
            String s3 = buttons[2][j].getText();

            if (!s1.isEmpty() && s1.equals(s2) && s2.equals(s3)) {
                winner = s1;

            }

        }
// diagonal
        for (int i = 0; i < 3; i++) {
            String s1 = buttons[0][0].getText();
            String s2 = buttons[1][1].getText();
            String s3 = buttons[2][2].getText();

            if (!s1.isEmpty() && s1.equals(s2) && s2.equals(s3)) {
                winner = s1;

            }

        }

        for (int i = 0; i < 3; i++) {
            String s1 = buttons[0][2].getText();
            String s2 = buttons[1][1].getText();
            String s3 = buttons[2][0].getText();

            if (!s1.isEmpty() && s1.equals(s2) && s2.equals(s3)) {
                winner = s1;

            }

        }

        if (winner != null) {
            JOptionPane.showMessageDialog(frame, "Player " + winner + " won");
            resetGame();
            return;

        }

// draw
        int emptyButtons = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (buttons[i][j].getText().toString().isEmpty()) {
                    emptyButtons++;

                }

            }

        }

        if (emptyButtons == 0) {
            JOptionPane.showMessageDialog(frame, "Draw!");
            resetGame();
            return;

        }

        if (playerXTurn) {
            label.setText("Player X Turn");
        } else {
            label.setText("Player 0 Turn");
        }
    }

    public void resetGame() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
            }
        }

        calculateFirstTurn();
        if (playerXTurn) {
            label.setText("Player X Turn");
        } else {
            label.setText("Player 0 Turn");
        }
    }
}
