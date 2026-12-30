import java.awt.*;
import java.awt.event.*;

public class Main extends Frame implements ActionListener, ItemListener {
    Choice city = new Choice();
    java.awt.List subjects = new java.awt.List(3);

     Main() {
         super("Event Classes");
         setLayout(new FlowLayout());
         Button save = new Button("Save");
         Checkbox agree = new Checkbox("I agree");
         city.add("Hyderabad");
         city.add("Chennai");
         subjects.add("Java");
         subjects.add("DBMS");
         subjects.add("OS");
         save.addActionListener(this); // source -> listener registration
         agree.addItemListener(this);
         city.addItemListener(this);
         subjects.addItemListener(this);
         add(save);
         add(agree);
         add(city);
         add(subjects);
         addWindowListener(new WindowAdapter() {
              public void windowClosing(WindowEvent e) {
                  System.out.println(e.getClass().getSimpleName() + ": window closing");
                  dispose();
              }
         });
         setSize(330, 150);
         setVisible(true);
     }

     public void actionPerformed(ActionEvent e) {
         System.out.println(e.getClass().getSimpleName() + " from Button: "
                 + e.getActionCommand());
     }

     public void itemStateChanged(ItemEvent e) {
         String src = e.getSource().getClass().getSimpleName();
         String state = e.getStateChange() == ItemEvent.SELECTED ? "SELECTED" : "DESELECTED";
         System.out.println(e.getClass().getSimpleName() + " from " + src + ": " + e.getItem()
                 + " " + state);
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM