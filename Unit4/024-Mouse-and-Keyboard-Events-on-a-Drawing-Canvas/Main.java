 import java.awt.*;
 import java.awt.event.*;
 import java.util.ArrayList;

 public class Main extends Canvas implements KeyListener {
     ArrayList<Point> points = new ArrayList<>();
     Color color = Color.BLUE;

      Main() {
          setBackground(Color.WHITE);
          addKeyListener(this);
          addMouseListener(new MouseAdapter() { // adapter: only one method







                @Override
                public void mouseClicked(MouseEvent e) {
                    points.add(e.getPoint());
                    System.out.println("Dot at (" + e.getX() + ", " + e.getY() + "), total "
                            + points.size());
                    repaint();
                }
          });
     }

     @Override
     public void paint(Graphics g) {
         g.setColor(color);
         for (Point p : points) g.fillOval(p.x - 6, p.y - 6, 12, 12);
         g.setColor(Color.DARK_GRAY);
         g.drawString("Click to draw. Keys: R G B colour, C clear", 10, 20);
     }

     public void keyPressed(KeyEvent e) {
     }

     public void keyReleased(KeyEvent e) {
     }

     public void keyTyped(KeyEvent e) {
         char c = Character.toUpperCase(e.getKeyChar());
         if (c == 'R') color = Color.RED;
         else if (c == 'G') color = Color.GREEN;
         else if (c == 'B') color = Color.BLUE;
         else if (c == 'C') points.clear();
         System.out.println("Key '" + c + "' -> dots " + points.size());
         repaint();
     }

    public static void main(String[] args) {
        Frame f = new Frame("Canvas Events");
        Main canvas = new Main();
        f.add(canvas);
        f.setSize(320, 220);
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });
        f.setVisible(true);
        canvas.requestFocus();
    }
} // END OF PROGRAM