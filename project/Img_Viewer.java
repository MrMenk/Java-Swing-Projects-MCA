

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;

public class Img_Viewer extends JFrame implements ActionListener {

    JLabel imageLabel;
    JButton nextBtn, prevBtn;

    ArrayList<ImageIcon> images = new ArrayList<>();
    int currentIndex = 0;

    public Img_Viewer() {
        setTitle("Image Viewer");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        imageLabel = new JLabel("", JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        JPanel panel = new JPanel();
        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");

        panel.add(prevBtn);
        panel.add(nextBtn);
        add(panel, BorderLayout.SOUTH);

        prevBtn.addActionListener(this);
        nextBtn.addActionListener(this);

        loadImagesFromFolder();   // 🔥 dynamic loading
        displayImage();

        setVisible(true);
    }

    // Load all images from "images" folder
    private void loadImagesFromFolder() {
        File folder = new File("images");

        if (!folder.exists() || !folder.isDirectory()) {
            JOptionPane.showMessageDialog(this, "Images folder not found!");
            return;
        }

        File[] files = folder.listFiles();

        for (File file : files) {
            String name = file.getName().toLowerCase();

            // accept all common formats
            if (name.endsWith(".jpg") || name.endsWith(".png") || name.endsWith(".jpeg")) {
                images.add(new ImageIcon(file.getAbsolutePath()));
            }
        }

        if (images.size() == 0) {
            JOptionPane.showMessageDialog(this, "No images found in folder!");
        }
    }

    private void displayImage() {
        if (images.size() == 0) return;

        Image img = images.get(currentIndex).getImage();
        Image scaled = img.getScaledInstance(700, 450, Image.SCALE_SMOOTH);

        imageLabel.setIcon(new ImageIcon(scaled));
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == nextBtn) {
            currentIndex = (currentIndex + 1) % images.size();
            displayImage();
        }

        if (e.getSource() == prevBtn) {
            currentIndex = (currentIndex - 1 + images.size()) % images.size();
            displayImage();
        }
    }

    public static void main(String[] args) {
        new Img_Viewer();
    }
}