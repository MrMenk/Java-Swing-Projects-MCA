
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class MCQ_App extends JFrame implements ActionListener {

    JLabel questionLabel;
    JRadioButton opt1, opt2, opt3, opt4;
    JButton nextBtn, prevBtn, submitBtn;
    ButtonGroup group;

    int current = 0;
    int score = 0;

    // Questions
    String[] questions = {
        "Java is developed by?",
        "Which is not a primitive type?",
        "Which keyword is used for inheritance?",
        "Which package is used for Swing?"
    };

    String[][] options = {
        {"Microsoft", "Sun Microsystems", "Google", "Apple"},
        {"int", "float", "String", "char"},
        {"extends", "implements", "inherits", "super"},
        {"java.io", "java.awt", "javax.swing", "java.net"}
    };

    int[] answers = {1, 2, 0, 2}; // correct option index

    int[] userAnswers = new int[questions.length];

    public MCQ_App() {
        setTitle("MCQ Quiz App");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        questionLabel = new JLabel();

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        group = new ButtonGroup();
        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        nextBtn = new JButton("Next");
        prevBtn = new JButton("Previous");
        submitBtn = new JButton("Submit");

        nextBtn.addActionListener(this);
        prevBtn.addActionListener(this);
        submitBtn.addActionListener(this);

        setLayout(new GridLayout(7, 1));

        add(questionLabel);
        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);
        add(prevBtn);
        add(nextBtn);
        add(submitBtn);

        loadQuestion();

        setVisible(true);
    }

    void loadQuestion() {
        questionLabel.setText("Q" + (current + 1) + ": " + questions[current]);

        opt1.setText(options[current][0]);
        opt2.setText(options[current][1]);
        opt3.setText(options[current][2]);
        opt4.setText(options[current][3]);

        group.clearSelection();

        if (userAnswers[current] != -1) {
            switch (userAnswers[current]) {
                case 0:
                    opt1.setSelected(true);
                    break;
                case 1:
                    opt2.setSelected(true);
                    break;
                case 2:
                    opt3.setSelected(true);
                    break;
                case 3:
                    opt4.setSelected(true);
                    break;
            }
        }
    }

    void saveAnswer() {
        if (opt1.isSelected()) {
            userAnswers[current] = 0; 
        }else if (opt2.isSelected()) {
            userAnswers[current] = 1; 
        }else if (opt3.isSelected()) {
            userAnswers[current] = 2; 
        }else if (opt4.isSelected()) {
            userAnswers[current] = 3; 
        }else {
            userAnswers[current] = -1;
        }
    }

    void calculateScore() {
        score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] == answers[i]) {
                score++;
            }
        }
        JOptionPane.showMessageDialog(this, "Your Score: " + score + "/" + questions.length);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        saveAnswer();

        if (e.getSource() == nextBtn) {
            if (current < questions.length - 1) {
                current++;
                loadQuestion();
            }
        } else if (e.getSource() == prevBtn) {
            if (current > 0) {
                current--;
                loadQuestion();
            }
        } else if (e.getSource() == submitBtn) {
            calculateScore();
        }
    }

    public static void main(String[] args) {
        MCQ_App app = new MCQ_App();

        // initialize answers
        for (int i = 0; i < app.userAnswers.length; i++) {
            app.userAnswers[i] = -1;
        }
    }
}
