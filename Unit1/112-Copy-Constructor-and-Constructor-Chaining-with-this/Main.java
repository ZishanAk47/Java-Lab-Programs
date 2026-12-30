class Point {
    int x, y;

     Point() {
         this(0, 0); // calls Point(int, int)
     }

     Point(int x, int y) {
         this.x = x;
         this.y = y;
     }

     Point(Point other) { // copy constructor
         this(other.x, other.y);
     }

     public String toString() {
         return "(" + x + ", " + y + ")";
     }
}

public class Main {
    public static void main(String[] args) {
        Point origin = new Point();
        Point p = new Point(3, 4);
        Point q = new Point(p); // independent copy
        q.x = 99;
        System.out.println("origin = " + origin);
        System.out.println("p = " + p + ", q = " + q);
    }
} // END OF PROGRAM