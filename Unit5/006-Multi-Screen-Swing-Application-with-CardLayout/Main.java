import java.awt.*;
import java.util.*;
import javax.swing.*;

public class Main {
    CardLayout cards = new CardLayout();
    JPanel root = new JPanel(cards);
    Map<String, String> users = new HashMap<>();
    JTextField loginUser = new JTextField(12), regUser = new JTextField(12);
    JPasswordField loginPass = new JPasswordField(12), regPass = new JPasswordField(12);
    JLabel loginMsg = new JLabel(" "), welcome = new JLabel();

     Main() {
         JFrame f = new JFrame("CardLayout Demo");
         JPanel login = new JPanel(new GridLayout(4, 2, 5, 5));
         login.add(new JLabel("User:"));
         login.add(loginUser);
         login.add(new JLabel("Password:"));
         login.add(loginPass);
         login.add(button("Login", () -> login()));
         login.add(button("Create account", () -> show("register")));
         login.add(loginMsg);
         JPanel reg = new JPanel(new GridLayout(3, 2, 5, 5));
         reg.add(new JLabel("New user:"));
         reg.add(regUser);
         reg.add(new JLabel("New password:"));
         reg.add(regPass);
         reg.add(button("Register", () -> register()));
         reg.add(button("Back", () -> show("login")));
         JPanel dash = new JPanel(new BorderLayout());
         dash.add(welcome, BorderLayout.CENTER);
         dash.add(button("Logout", () -> show("login")), BorderLayout.SOUTH);
         root.add(login, "login");
         root.add(reg, "register");
         root.add(dash, "dashboard");
         f.add(root);
         f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         f.setSize(340, 170);
         f.setVisible(true);
     }

     JButton button(String text, Runnable action) {
         JButton b = new JButton(text);
         b.addActionListener(e -> action.run());
         return b;
     }

     void show(String card) {








           cards.show(root, card);
           System.out.println("Screen: " + card);
      }

      void register() {
          users.put(regUser.getText(), new String(regPass.getPassword()));
          System.out.println("Registered user " + regUser.getText());
          show("login");
      }

      void login() {
          String u = loginUser.getText(), p = new String(loginPass.getPassword());
          if (p.equals(users.get(u))) {
              welcome.setText("Welcome to your dashboard, " + u + "!");
              show("dashboard");
          } else {
              loginMsg.setText("Wrong user or password");
              System.out.println("Login failed for " + u);
          }
      }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
} // END OF PROGRAM