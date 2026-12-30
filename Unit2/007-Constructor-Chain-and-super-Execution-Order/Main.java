class A {
    A() {
        System.out.println("1. A() constructor");
    }

     void greet() {
         System.out.println("-> A.greet()");
     }
}

class B extends A {
    B() {
        super(); // optional here: the compiler would insert it
        System.out.println("2. B() constructor");
    }

     @Override
     void greet() {
         super.greet();
         System.out.println("-> B.greet()");
     }
}

class C extends B {
    String msg;

     C(String msg) {
         super();
         this.msg = msg;
         System.out.println("3. C(String) constructor: " + msg);
     }

     @Override
     void greet() {
         super.greet();
         System.out.println("-> C.greet()");
     }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("Creating C:");
        C obj = new C("hello");
        System.out.println("Calling obj.greet():");
        obj.greet();
    }
} // END OF PROGRAM