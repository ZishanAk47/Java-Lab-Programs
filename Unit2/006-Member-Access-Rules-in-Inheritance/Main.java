class Parent {
    public int a = 10;
    protected int b = 20;
    int c = 30; // default access
    private int d = 40;

     public int getD() {
         return d;
     }
}

class Child extends Parent {
    void show() {
        System.out.println("public a = " + a);
        System.out.println("protected b = " + b);
        System.out.println("default c = " + c);
        // System.out.println("private d = " + d); // error: d has private access in Parent
        System.out.println("private d via getD() = " + getD());
    }
}

public class Main {
    public static void main(String[] args) {
        new Child().show();
    }
} // END OF PROGRAM