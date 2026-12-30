  interface Drawable {
      void draw();
  }

  interface Printable {
      void print();
  }

  abstract class Shape {
      String name;

        Shape(String name) {
            this.name = name;
        }

        abstract double area(); // no body: every subclass must supply it

        void describe() { // concrete method shared by all shapes
            System.out.printf("%s has area %.2f%n", name, area());
        }
  }

  class Circle extends Shape implements Drawable, Printable {
      double r;

        Circle(double r) {
            super("Circle");
            this.r = r;








     }

     double area() {
         return Math.PI * r * r;
     }

     public void draw() {
         System.out.println("Drawing a circle of radius " + r);
     }

     public void print() {
         System.out.println("Printing circle details");
     }
}

class Square extends Shape implements Drawable, Printable {
    double side;

     Square(double side) {
         super("Square");
         this.side = side;
     }

     double area() {
         return side * side;
     }

     public void draw() {
         System.out.println("Drawing a square of side " + side);
     }

     public void print() {
         System.out.println("Printing square details");
     }
}

public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(2), new Square(3)};
        for (Shape s : shapes) {
            s.describe();
            Drawable d = (Drawable) s;
            d.draw();
            Printable p = (Printable) s;
            p.print();
        }
        // Shape s = new Shape("x"); // error: Shape is abstract; cannot be instantiated
    }
} // END OF PROGRAM