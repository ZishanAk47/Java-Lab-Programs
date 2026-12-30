import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class Main extends Applet {
    public void paint(Graphics g) {
        g.setColor(Color.BLUE);
        g.drawLine(20, 20, 220, 20);
        g.setColor(Color.RED);
        g.drawRect(20, 40, 90, 50);
        g.setColor(new Color(0, 128, 0)); // custom RGB colour
        g.fillRect(130, 40, 90, 50);
        g.setColor(Color.MAGENTA);
        g.drawOval(20, 110, 90, 50);
        g.setColor(Color.ORANGE);
        g.fillOval(130, 110, 90, 50);
        g.setColor(Color.BLACK);
        g.setFont(new Font("Serif", Font.BOLD, 16));
        g.drawString("Graphics in Java AWT", 30, 190);
    }

    public static void main(String[] args) {
        Main applet = new Main();
        Frame f = new Frame("paint(Graphics) demo");
        f.add(applet);
        f.setSize(260, 240);
        applet.init();
        applet.start();
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                f.dispose();
            }
        });
        f.setVisible(true);
        System.out.println("Window shown; the drawing is done by paint(Graphics)");
    }
} // END OF PROGRAM