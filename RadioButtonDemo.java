 import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class RadioButtonDemo extends JFrame implements ActionListener {
    private JRadioButton bird, cat, dog, rabbit, pig;
    private ButtonGroup group;
    private JLabel imageLabel;

    public RadioButtonDemo() {
        // Basic window setup
        setTitle("RadioButtonDemo");
        setSize(550, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Using FlowLayout to match the side-by-side look in your assignment
        setLayout(new FlowLayout(FlowLayout.CENTER, 30, 20));

        // 1. Create Radio Buttons
        bird = new JRadioButton("Bird");
        cat = new JRadioButton("Cat");
        dog = new JRadioButton("Dog");
        rabbit = new JRadioButton("Rabbit");
        pig = new JRadioButton("Pig", true); // Pig selected by default

        // 2. Group them so only one can be selected
        group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        // 3. Add ActionListeners
        bird.addActionListener(this);
        cat.addActionListener(this);
        dog.addActionListener(this);
        rabbit.addActionListener(this);
        pig.addActionListener(this);

        // 4. Panel for buttons (Stacked vertically)
        JPanel radioPanel = new JPanel(new GridLayout(5, 1));
        radioPanel.add(bird);
        radioPanel.add(cat);
        radioPanel.add(dog);
        radioPanel.add(rabbit);
        radioPanel.add(pig);

        // 5. Image Display Area
        // Load the initial pig image
        imageLabel = new JLabel(new ImageIcon("pig.png"));
        
        // Add components to frame
        add(radioPanel);
        add(imageLabel);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String petName = e.getActionCommand();
        String fileName = petName.toLowerCase() + ".png";

        // Requirement: Display selection using a message box
        JOptionPane.showMessageDialog(this, "You selected the " + petName);

        // Update the image label
        ImageIcon icon = new ImageIcon(fileName);
        
        // Validation check for the terminal
        if (icon.getIconWidth() == -1) {
            System.out.println("Error: Could not find " + fileName + " in the folder.");
        } else {
            imageLabel.setIcon(icon);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo();
        });
    }
}
