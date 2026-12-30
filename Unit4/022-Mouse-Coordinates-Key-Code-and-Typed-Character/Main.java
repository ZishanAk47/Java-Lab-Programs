 import java.awt.*;
 import java.awt.event.*;

 public class Main extends Frame implements MouseListener, MouseMotionListener, KeyListener {
     Label status = new Label("Click or type inside this window");

      Main() {
          super("Mouse and Key Events");
          add(status, BorderLayout.SOUTH);
          addMouseListener(this); // register this object as the listener
          addMouseMotionListener(this);








          addKeyListener(this);
          addWindowListener(new WindowAdapter() {
              public void windowClosing(WindowEvent e) {
                  dispose();
              }
          });
          setSize(360, 200);
          setVisible(true);
     }

     void show(String s) {
         status.setText(s);
         System.out.println(s);
     }

     public void mouseClicked(MouseEvent e) {
         show("Mouse clicked at (" + e.getX() + ", " + e.getY() + ")");
     }

     public void mousePressed(MouseEvent e) {
     }

     public void mouseReleased(MouseEvent e) {
     }

     public void mouseEntered(MouseEvent e) {
     }

     public void mouseExited(MouseEvent e) {
     }

     public void mouseMoved(MouseEvent e) {
     }

     public void mouseDragged(MouseEvent e) {
         show("Mouse dragged to (" + e.getX() + ", " + e.getY() + ")");
     }

     public void keyPressed(KeyEvent e) {
         show("Key pressed: code " + e.getKeyCode() + " ("
                 + KeyEvent.getKeyText(e.getKeyCode()) + ")");
     }

     public void keyReleased(KeyEvent e) {
     }

     public void keyTyped(KeyEvent e) {
         show("Key typed: character '" + e.getKeyChar() + "'");
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM