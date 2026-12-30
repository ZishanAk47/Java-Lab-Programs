import java.awt.*;
import java.awt.event.*;

public class Main extends Frame {
    Label info = new Label("Clicks: 0 Typed: ");
    int clicks = 0;
    StringBuilder typed = new StringBuilder();

     class ClickHandler extends MouseAdapter { // only one method needed
         @Override
         public void mousePressed(MouseEvent e) {
             clicks++;
             update("click at " + e.getX() + "," + e.getY());
         }
     }

     class TypeHandler extends KeyAdapter {
         @Override
         public void keyTyped(KeyEvent e) {
             typed.append(e.getKeyChar());
             update("typed '" + e.getKeyChar() + "'");
         }
     }

     Main() {
         super("Adapter Classes");
         add(info, BorderLayout.SOUTH);
         addMouseListener(new ClickHandler());
         addKeyListener(new TypeHandler());
         addWindowListener(new WindowAdapter() { // WindowAdapter: only windowClosing
              @Override
              public void windowClosing(WindowEvent e) {
                  dispose();
              }
         });
         setSize(340, 180);
         setVisible(true);
     }

     void update(String what) {
         info.setText("Clicks: " + clicks + " Typed: " + typed);
         System.out.println(what + " -> clicks " + clicks + ", word \"" + typed + "\"");
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM