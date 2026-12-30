import java.awt.*;
import java.awt.event.*;

public class Main extends Frame {
    Label display = new Label("Press a key", Label.CENTER);

     Main() {
         super("Layout Managers");
         setLayout(new BorderLayout(5, 5));
         add(display, BorderLayout.NORTH);
         Panel keypad = new Panel(new GridLayout(3, 3, 4, 4));
         for (int i = 1; i <= 9; i++) keypad.add(button(String.valueOf(i)));
         add(keypad, BorderLayout.CENTER);
         add(button("West"), BorderLayout.WEST);
         add(button("East"), BorderLayout.EAST);
         Panel flow = new Panel(new FlowLayout(FlowLayout.CENTER));
         flow.add(button("Clear"));
         flow.add(button("OK"));
         add(flow, BorderLayout.SOUTH);
         addWindowListener(new WindowAdapter() {
              public void windowClosing(WindowEvent e) {
                  dispose();
              }
         });
         setSize(300, 260);
         setVisible(true);
     }

     Button button(String text) {
         Button b = new Button(text);
         b.addActionListener(e -> {
             display.setText("Pressed " + text);
             System.out.println("Pressed " + text);
         });
         return b;
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM