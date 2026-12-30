import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

class StudentStore { // stands for a database table
    private final List<Object[]> rows = new ArrayList<>(List.of(
            new Object[] {101, "Asha", 88}, new Object[] {102, "Ravi", 76},
                    new Object[] {103, "Meera", 93}));

     List<Object[]> findAll() {
         return rows;
     }

     void add(Object[] r) {
         rows.add(r);
     }
}

public class Main {
    StudentStore store = new StudentStore();
    DefaultTableModel model = new DefaultTableModel(new String[] {"Roll", "Name", "Marks"},
            0);
    JTable table = new JTable(model);
    JLabel info = new JLabel("Select a row");

     Main() {
         JFrame f = new JFrame("Student Records");
         refresh();
         table.getSelectionModel().addListSelectionListener(e -> {
              int r = table.getSelectedRow();
              if (!e.getValueIsAdjusting() && r >= 0) {
                  String s = "Selected: " + model.getValueAt(r, 1) + " (roll "
                          + model.getValueAt(r, 0) + ", marks " + model.getValueAt(r, 2) + ")";
                  info.setText(s);
                  System.out.println(s);
              }
         });
         JButton add = new JButton("Add record"), ref = new JButton("Refresh");
         add.addActionListener(e -> {
              store.add(new Object[] {104, "Kiran", 81});
              System.out.println("Record added to the store; table rows still "
                      + model.getRowCount());
         });
         ref.addActionListener(e -> refresh());
         JPanel buttons = new JPanel();
         buttons.add(add);
         buttons.add(ref);
         f.add(new JScrollPane(table), BorderLayout.CENTER);
         f.add(buttons, BorderLayout.NORTH);
         f.add(info, BorderLayout.SOUTH);
         f.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
         f.setSize(360, 220);
         f.setVisible(true);
     }









      void refresh() {
          model.setRowCount(0); // clear
          for (Object[] r : store.findAll()) model.addRow(r);
          System.out.println("Table refreshed: " + model.getRowCount() + " rows");
      }

     public static void main(String[] args) {
         SwingUtilities.invokeLater(Main::new);
     }
 } // END OF PROGRAM