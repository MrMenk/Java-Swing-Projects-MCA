
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;
import javax.swing.*;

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

        // Image display
        imageLabel = new JLabel("", JLabel.CENTER);
        add(imageLabel, BorderLayout.CENTER);

        // Buttons
        JPanel panel = new JPanel();
        prevBtn = new JButton("Previous");
        nextBtn = new JButton("Next");

        panel.add(prevBtn);
        panel.add(nextBtn);
        add(panel, BorderLayout.SOUTH);

        prevBtn.addActionListener(this);
        nextBtn.addActionListener(this);

        loadImages();     // load 10 images
        displayImage();   // show first image

        setVisible(true);
    }

    // Load exactly 10 images from folder
    private void loadImages() {
        for (int i = 1; i <= 10; i++) {
            String path = "images/img" + i + ".jpg"; // change extension if needed
            File file = new File(path);

            if (file.exists()) {
                images.add(new ImageIcon(path));
            } else {
                System.out.println("Missing: " + path);
            }
        }

        if (images.size() == 0) {
            JOptionPane.showMessageDialog(this, "No images found!");
        }
    }

    // Display current image
    private void displayImage() {
        if (images.size() == 0) {
            return;
        }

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
