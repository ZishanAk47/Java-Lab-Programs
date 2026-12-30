import java.awt.*;
import java.awt.event.*;

public class Main extends Frame {
    TextField name = new TextField(15);
    Checkbox hostel = new Checkbox("Needs hostel");
    Choice branch = new Choice();
    Label result = new Label("Fill the form and click Submit");

     Main() {
         super("Student Form (AWT)");
         branch.add("CSE");
         branch.add("IT");
         branch.add("ECE");
         Panel form = new Panel(new GridLayout(3, 2, 6, 6)); // 3 rows, 2 columns
         form.add(new Label("Name:"));
         form.add(name);
         form.add(new Label("Branch:"));
         form.add(branch);
         form.add(new Label("Hostel:"));
         form.add(hostel);
         Button submit = new Button("Submit");
         Panel buttons = new Panel(new FlowLayout());
         buttons.add(submit);
         setLayout(new BorderLayout(8, 8));
         add(form, BorderLayout.NORTH);
         add(buttons, BorderLayout.CENTER);
         add(result, BorderLayout.SOUTH);
         submit.addActionListener(e -> {
              String msg = name.getText() + ", " + branch.getSelectedItem()
                      + (hostel.getState() ? ", hostel" : ", day scholar");
              result.setText("Submitted: " + msg);
              System.out.println("Submitted: " + msg);
         });
         addWindowListener(new WindowAdapter() {
              public void windowClosing(WindowEvent e) {
                  dispose();
              }
         });
         setSize(360, 200);
         setVisible(true);
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM