package pack2;

import pack1.A;

public class D {
    public void test() {
        A a = new A();
        System.out.println("public = " + a.pub);
        // System.out.println(a.pro); // error: pro has protected access in A
        // System.out.println(a.def); // error: def is not public in A
        System.out.println("only public members are visible here");
    }
} // END OF FILE

