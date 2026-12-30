import java.applet.Applet;
import java.awt.*;
import java.awt.event.*;

public class Main extends Applet {
    StringBuilder log = new StringBuilder();
    boolean painted = false;

     void note(String s) {
         log.append(s).append(' ');
         System.out.println(s + "() called");
     }

     public void init() {
         note("init");
         setBackground(new Color(231, 238, 247));
     }

     public void start() {
         note("start");
     }

     public void stop() {
         note("stop");
     }

     public void destroy() {
         note("destroy");
     }

     public void paint(Graphics g) {
         if (!painted) {
             painted = true;
             System.out.println("paint() called");
         }
         g.setColor(new Color(31, 78, 121));
         g.fillRoundRect(15, 15, 250, 40, 15, 15);
         g.setColor(Color.WHITE);
         g.drawString("Applet life cycle", 25, 40);
         g.setColor(Color.BLACK);
         g.drawString("Calls so far: " + log, 15, 80);








          g.drawOval(15, 95, 60, 40);
          g.fillRect(95, 95, 60, 40);
     }

    public static void main(String[] args) {
        Main applet = new Main();
        Frame f = new Frame("Applet Life Cycle");
        applet.init(); // what a browser did
        applet.start();
        f.add(applet);
        f.setSize(300, 200);
        f.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                applet.stop();
                applet.destroy();
                f.dispose();
            }
        });
        f.setVisible(true);
    }
} // END OF PROGRAM