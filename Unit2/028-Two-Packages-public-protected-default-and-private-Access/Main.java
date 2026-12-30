import pack1.B;
import pack2.C;
import pack2.D;

public class Main {
    public static void main(String[] args) {
        System.out.println("Same package (pack1.B):");
        new B().test();
        System.out.println("Subclass in other package (pack2.C):");
        new C().test();
        System.out.println("Non-subclass in other package (pack2.D):");
        new D().test();
    }
} // END OF PROGRAM