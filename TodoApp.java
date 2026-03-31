
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TodoApp extends JFrame implements ActionListener {

    JTextField taskField;
    JButton addButton, deleteButton;
    JList<String> taskList;
    DefaultListModel<String> listModel;

    public TodoApp() {
        setTitle("To-Do List");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Input field
        taskField = new JTextField();

        // Buttons
        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");

        addButton.addActionListener(this);
        deleteButton.addActionListener(this);

        // List Model
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(taskList);

        // Top panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        // Layout
        setLayout(new BorderLayout());
        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {
            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Enter a task!");
            }
        } else if (e.getSource() == deleteButton) {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            } else {
                JOptionPane.showMessageDialog(this, "Select a task to delete!");
            }
        }
    }

    public static void main(String[] args) {
        new TodoApp();
    }
}
