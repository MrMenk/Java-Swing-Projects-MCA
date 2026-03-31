
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CntactBook extends JFrame implements ActionListener {

    JTextField nameField, phoneField, emailField;
    JButton addBtn, updateBtn, deleteBtn, clearBtn;

    JTable table;
    DefaultTableModel model;

    int selectedRow = -1;

    public CntactBook() {
        setTitle("Contact Book");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top Panel (Form)
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        addBtn = new JButton("Add");
        updateBtn = new JButton("Update");

        formPanel.add(addBtn);
        formPanel.add(updateBtn);

        add(formPanel, BorderLayout.NORTH);

        // Table
        model = new DefaultTableModel(new String[]{"Name", "Phone", "Email"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();
        deleteBtn = new JButton("Delete");
        clearBtn = new JButton("Clear");

        bottomPanel.add(deleteBtn);
        bottomPanel.add(clearBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // Actions
        addBtn.addActionListener(this);
        updateBtn.addActionListener(this);
        deleteBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        // Table row click
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                selectedRow = table.getSelectedRow();

                nameField.setText(model.getValueAt(selectedRow, 0).toString());
                phoneField.setText(model.getValueAt(selectedRow, 1).toString());
                emailField.setText(model.getValueAt(selectedRow, 2).toString());
            }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addBtn) {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String email = emailField.getText();

            if (!name.isEmpty() && !phone.isEmpty()) {
                model.addRow(new Object[]{name, phone, email});
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Name & Phone required!");
            }
        } else if (e.getSource() == updateBtn) {
            if (selectedRow != -1) {
                model.setValueAt(nameField.getText(), selectedRow, 0);
                model.setValueAt(phoneField.getText(), selectedRow, 1);
                model.setValueAt(emailField.getText(), selectedRow, 2);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to update!");
            }
        } else if (e.getSource() == deleteBtn) {
            if (selectedRow != -1) {
                model.removeRow(selectedRow);
                clearFields();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete!");
            }
        } else if (e.getSource() == clearBtn) {
            clearFields();
        }
    }

    void clearFields() {
        nameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        selectedRow = -1;
    }

    public static void main(String[] args) {
        new CntactBook();
    }
}
