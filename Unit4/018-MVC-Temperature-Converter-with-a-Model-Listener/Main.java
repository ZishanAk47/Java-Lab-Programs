 import java.awt.*;
 import java.awt.event.*;
 import java.util.*;
 import java.util.function.Consumer;

 class TemperatureModel { // MODEL
     private double celsius;
     private final java.util.List<Consumer<TemperatureModel>> listeners = new ArrayList<>();

      void addListener(Consumer<TemperatureModel> l) {
          listeners.add(l);
      }









     void setCelsius(double c) {
         celsius = c;
         for (Consumer<TemperatureModel> l : listeners) l.accept(this); // notify views
     }

     double celsius() {
         return celsius;
     }

     double fahrenheit() {
         return celsius * 9 / 5 + 32;
     }
}

class TemperatureView extends Frame { // VIEW
    TextField input = new TextField("0", 8);
    Button convert = new Button("Convert");
    Label output = new Label("0.0 C = 32.0 F (press Convert)");

     TemperatureView(TemperatureModel model) {
         super("MVC Temperature Converter");
         setLayout(new FlowLayout());
         add(new Label("Celsius:"));
         add(input);
         add(convert);
         add(output);
         model.addListener(m -> output.setText(m.celsius() + " C = " + m.fahrenheit() + " F"));
         setSize(380, 110);
     }
}

class TemperatureController { // CONTROLLER
    TemperatureController(TemperatureModel model, TemperatureView view) {
        view.convert.addActionListener(e -> {
            try {
                model.setCelsius(Double.parseDouble(view.input.getText().trim()));
                System.out.println("Converted: " + view.output.getText());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid input: " + view.input.getText());
            }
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
        TemperatureModel model = new TemperatureModel();
        model.addListener(m -> System.out.println("[model changed] celsius = "
                + m.celsius()));
        TemperatureView view = new TemperatureView(model);
        new TemperatureController(model, view);
        view.setVisible(true);









    }
} // END OF PROGRAM