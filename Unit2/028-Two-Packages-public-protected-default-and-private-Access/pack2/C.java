package pack2;

import pack1.A;

public class C extends A {
    public void test() {
        System.out.println("public = " + pub);
        System.out.println("protected (inherited) = " + pro);
        // System.out.println(def); // error: def is not public in A
        // System.out.println(pri); // error: pri has private access in A
    }
} // END OF FILE









