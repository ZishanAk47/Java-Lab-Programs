import java.awt.*;
import java.awt.event.*;

public class Main extends Frame implements ActionListener {
    Label status = new Label("Choose a menu item");

     Main() {
         super("Menus and Dialog");
         MenuBar bar = new MenuBar();
         Menu file = new Menu("File");
         Menu help = new Menu("Help");
         for (String s : new String[] {"New", "Open", "Exit"}) {
              MenuItem mi = new MenuItem(s);
              mi.addActionListener(this);
              file.add(mi);
         }
         MenuItem about = new MenuItem("About");
         about.addActionListener(this);
         help.add(about);
         bar.add(file);
         bar.add(help);
         setMenuBar(bar);
         add(status, BorderLayout.SOUTH);
         setSize(340, 200);
         setVisible(true);
     }

     public void actionPerformed(ActionEvent e) {
         String cmd = e.getActionCommand();
         System.out.println("Menu selected: " + cmd);
         status.setText("Last choice: " + cmd);
         if (cmd.equals("About")) showAbout();
         if (cmd.equals("Exit")) dispose();
     }

     void showAbout() {
         Dialog d = new Dialog(this, "About", true); // modal dialog
         d.setLayout(new FlowLayout());
         d.add(new Label("Java Programming - AWT menus demo"));
         Button ok = new Button("OK");
         ok.addActionListener(e -> {
             System.out.println("Dialog closed with OK");
             d.dispose();
         });
         d.add(ok);
         d.setSize(280, 110);
         d.setVisible(true); // waits here until the dialog is closed
     }

    public static void main(String[] args) {
        new Main();
    }
} // END OF PROGRAM