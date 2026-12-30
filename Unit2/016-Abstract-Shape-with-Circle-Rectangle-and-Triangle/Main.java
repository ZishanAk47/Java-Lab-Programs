abstract class Shape {
    abstract double area();

     abstract String name();
}

class Circle extends Shape {
    double r;

     Circle(double r) {
         this.r = r;
     }

     double area() {
         return Math.PI * r * r;
     }

     String name() {
         return "Circle(r=" + r + ")";
     }
}

class Rectangle extends Shape {
    double l, b;

     Rectangle(double l, double b) {
         this.l = l;
         this.b = b;
     }

     double area() {
         return l * b;
     }

     String name() {
         return "Rectangle(" + l + "x" + b + ")";
     }
}

class Triangle extends Shape {
    double base, height;

     Triangle(double base, double height) {
         this.base = base;
         this.height = height;
     }

     double area() {
         return 0.5 * base * height;
     }

     String name() {
         return "Triangle(b=" + base + ", h=" + height + ")";
     }
}

public class Main {









      public static void main(String[] args) {
          Shape[] shapes = {new Circle(3), new Rectangle(4, 5), new Triangle(6, 8)};
          Shape largest = shapes[0];
          for (Shape s : shapes) {
              System.out.printf("%-22s area = %.2f%n", s.name(), s.area());
              if (s.area() > largest.area()) {
                  largest = s;
              }
          }
          System.out.println("Largest: " + largest.name());
      }
  } // END OF PROGRAM