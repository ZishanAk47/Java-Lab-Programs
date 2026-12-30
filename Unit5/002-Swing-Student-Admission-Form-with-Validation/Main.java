 import java.awt.*;
 import javax.swing.*;

 public class Main {
     JTextField name = new JTextField(15), email = new JTextField(15),
             phone = new JTextField(15);
     JComboBox<String> course = new JComboBox<>(new String[] {"-- select --", "CSE", "IT",
             "AI&DS", "ECE"});
     JLabel status = new JLabel("All fields are mandatory");
     JTextArea details = new JTextArea(5, 28);

      Main() {
          JFrame f = new JFrame("Student Admission Form");
          JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
          form.add(new JLabel("Name:"));
          form.add(name);
          form.add(new JLabel("E-mail:"));
          form.add(email);
          form.add(new JLabel("Phone:"));
          form.add(phone);
          form.add(new JLabel("Course:"));








           form.add(course);
           JButton submit = new JButton("Submit");
           submit.addActionListener(e -> submit());
           details.setEditable(false);
           JPanel south = new JPanel(new BorderLayout());
           south.add(status, BorderLayout.NORTH);
           south.add(new JScrollPane(details), BorderLayout.CENTER);
           f.setLayout(new BorderLayout(8, 8));
           f.add(form, BorderLayout.NORTH);
           f.add(submit, BorderLayout.CENTER);
           f.add(south, BorderLayout.SOUTH);
           f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
           f.pack();
           f.setVisible(true);
      }

      void submit() {
          StringBuilder err = new StringBuilder();
          if (name.getText().isBlank()) err.append("name; ");
          String emailRule = "[\\w.]+@[\\w.]+\\.[a-z]{2,}";
          if (!email.getText().matches(emailRule)) err.append("valid e-mail; ");
          if (!phone.getText().matches("\\d{10}")) err.append("10-digit phone; ");
          if (course.getSelectedIndex() == 0) err.append("course; ");
          if (err.length() > 0) {
              status.setForeground(Color.RED);
              status.setText("Please enter: " + err);
              System.out.println("Rejected, missing: " + err);
              return;
          }
          status.setForeground(new Color(0, 120, 0));
          status.setText("Admission form submitted");
          details.setText("Name: " + name.getText() + "\nE-mail: " + email.getText()
                  + "\nPhone: " + phone.getText() + "\nCourse: " + course.getSelectedItem());
          System.out.println("Submitted:\n" + details.getText());
      }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new); // build the GUI on the event thread
    }
} // END OF PROGRAM