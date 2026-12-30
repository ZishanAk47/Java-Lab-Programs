import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;

public class Main {
    JRadioButton male = new JRadioButton("Male"), female = new JRadioButton("Female"),
            other = new JRadioButton("Other");
    List<JCheckBox> langs = List.of(new JCheckBox("Java"), new JCheckBox("Python"),
            new JCheckBox("C++"));
    JCheckBox terms = new JCheckBox("I accept the terms");
    JLabel status = new JLabel("Make your selections and click Register");

     Main() {
         JFrame f = new JFrame("Registration");
         ButtonGroup gender = new ButtonGroup(); // only one radio button at a time
         JPanel g = new JPanel(new FlowLayout(FlowLayout.LEFT));
         g.add(new JLabel("Gender:"));
         for (JRadioButton r : new JRadioButton[] {male, female, other}) {
              gender.add(r);
              g.add(r);
         }
         JPanel l = new JPanel(new FlowLayout(FlowLayout.LEFT));
         l.add(new JLabel("Languages:"));
         for (JCheckBox c : langs) l.add(c);
         JButton reg = new JButton("Register");
         reg.addActionListener(e -> register());
         JPanel p = new JPanel(new GridLayout(5, 1));
         p.add(g);
         p.add(l);
         p.add(terms);
         p.add(reg);
         p.add(status);
         f.add(p);
         f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         f.setSize(430, 240);
         f.setVisible(true);
     }

     void register() {
         String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female"
                 : other.isSelected() ? "Other" : null;
         List<String> chosen = new ArrayList<>();
         for (JCheckBox c : langs) if (c.isSelected()) chosen.add(c.getText());
         String msg;
         if (gender == null) msg = "Error: select a gender";
         else if (chosen.isEmpty()) msg = "Error: select at least one language";
         else if (!terms.isSelected()) msg = "Error: accept the terms";
         else msg = "Registered: " + gender + ", languages " + chosen;
         status.setText(msg);
         System.out.println(msg);
     }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
} // END OF PROGRAM