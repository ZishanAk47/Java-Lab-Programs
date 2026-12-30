import java.awt.*;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Swing Basics");
            JLabel title = new JLabel("<html><b>Course Selection</b></html>");
            JTextField name = new JTextField(12);
            JComboBox<String> course = new JComboBox<>(new String[] {"Java", "Python",
                    "Web Development"});
            JLabel result = new JLabel("Type your name and choose a course");
            JButton show = new JButton("Show");
            Runnable update = () -> {
                String s = name.getText() + " selected " + course.getSelectedItem();
                result.setText(s);
                System.out.println(s);
            };
            name.addActionListener(e -> update.run()); // Enter in the text field
            course.addActionListener(e -> update.run()); // selection changed
            show.addActionListener(e -> update.run());
            JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT));
            p.add(new JLabel("Name:"));
            p.add(name);
            p.add(course);
            p.add(show);
            f.setLayout(new BorderLayout(5, 5));
            f.add(title, BorderLayout.NORTH);
            f.add(p, BorderLayout.CENTER);
            f.add(result, BorderLayout.SOUTH);
            f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            f.pack();
            f.setVisible(true);
        });
    }
} // END OF PROGRAM