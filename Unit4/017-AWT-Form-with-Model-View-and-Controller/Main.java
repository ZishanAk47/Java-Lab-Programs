 import java.awt.*;
 import java.awt.event.*;
 import java.util.*;

 class StudentModel { // MODEL: data and rules
     private final java.util.List<String> students = new ArrayList<>();

      String add(String name, String marksText) {
          if (name.isBlank()) return "Name is required";
          int m;
          try {
              m = Integer.parseInt(marksText.trim());
          } catch (NumberFormatException e) {
              return "Marks must be a number";
          }
          if (m < 0 || m > 100) return "Marks must be 0-100";
          students.add(name.trim() + " (" + m + ")");
          return "Added " + name.trim();
      }

      java.util.List<String> all() {
          return students;
      }
 }

 class StudentView extends Frame { // VIEW: only the window







      TextField name = new TextField(12), marks = new TextField(4);
      Button add = new Button("Add");
      TextArea list = new TextArea(6, 30);
      Label msg = new Label(" ");

      StudentView() {
          super("MVC Student Register");
          Panel top = new Panel();
          top.add(new Label("Name"));
          top.add(name);
          top.add(new Label("Marks"));
          top.add(marks);
          top.add(add);
          add(top, BorderLayout.NORTH);
          add(list, BorderLayout.CENTER);
          add(msg, BorderLayout.SOUTH);
          setSize(420, 240);
      }
}

class StudentController { // CONTROLLER: reacts to events
    StudentController(StudentModel model, StudentView view) {
        view.add.addActionListener(e -> {
            String result = model.add(view.name.getText(), view.marks.getText());
            view.msg.setText(result);
            view.list.setText(String.join("\n", model.all()));
            System.out.println(result + " -> " + model.all());
        });
        view.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                view.dispose();
            }
        });
    }
}

public class Main {
    public static void main(String[] args) {
        StudentModel model = new StudentModel();
        StudentView view = new StudentView();
        new StudentController(model, view);
        view.setVisible(true);
    }
} // END OF PROGRAM