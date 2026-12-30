class Base {
    Base make() {
        return new Base();
    }

     protected void info() {
         System.out.println("Base.info()");
     }

     static void kind() {
         System.out.println("static Base.kind()");
     }
}

class Derived extends Base {
    @Override
    Derived make() { // covariant return type
        return new Derived();
    }

     @Override
     public void info() { // wider access is allowed
         System.out.println("Derived.info()");
     }

     static void kind() { // hides Base.kind(), does not override it
         System.out.println("static Derived.kind()");
     }
     // private void info() { } // error: attempting to assign weaker access privileges
     // int make() { return 0; } // error: return type int is not compatible with Base
}

public class Main {
    public static void main(String[] args) {
        Base ref = new Derived();
        ref.info(); // overridden: object type decides
        System.out.println("make() returned " + ref.make().getClass().getSimpleName());
        ref.kind(); // static: reference type decides
        Derived.kind();
    }
} // END OF PROGRAM