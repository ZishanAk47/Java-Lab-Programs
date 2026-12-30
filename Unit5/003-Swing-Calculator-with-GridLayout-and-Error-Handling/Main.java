import java.awt.*;
import javax.swing.*;

public class Main {
    JTextField a = new JTextField(8), b = new JTextField(8);
    JLabel result = new JLabel("Result: ", SwingConstants.CENTER);

     Main() {
         JFrame f = new JFrame("Swing Calculator");
         JPanel inputs = new JPanel(new GridLayout(2, 2, 5, 5));
         inputs.add(new JLabel("First number:"));
         inputs.add(a);
         inputs.add(new JLabel("Second number:"));
         inputs.add(b);
         JPanel keys = new JPanel(new GridLayout(2, 2, 5, 5));
         for (String op : new String[] {"+", "-", "*", "/"}) {
              JButton btn = new JButton(op);
              btn.addActionListener(e -> calculate(op));
              keys.add(btn);
         }
         f.setLayout(new BorderLayout(8, 8));
         f.add(inputs, BorderLayout.NORTH);
         f.add(keys, BorderLayout.CENTER);
         f.add(result, BorderLayout.SOUTH);
         f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         f.setSize(280, 200);
         f.setVisible(true);
     }

     void calculate(String op) {
         String msg;
         try {
             double x = Double.parseDouble(a.getText().trim());
             double y = Double.parseDouble(b.getText().trim());
             if (op.equals("/") && y == 0) throw new ArithmeticException("division by zero");
             double r = switch (op) {
                 case "+" -> x + y;
                 case "-" -> x - y;
                 case "*" -> x * y;
                 default -> x / y;
             };
             msg = x + " " + op + " " + y + " = " + r;
         } catch (NumberFormatException e) {
             msg = "Error: invalid number";
         } catch (ArithmeticException e) {
             msg = "Error: " + e.getMessage();
         }
         result.setText("Result: " + msg);
         System.out.println(msg);
     }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::new);
    }
} // END OF PROGRAM