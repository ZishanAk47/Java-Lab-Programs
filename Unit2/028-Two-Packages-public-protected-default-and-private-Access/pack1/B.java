package pack1;

public class B {
    public void test() {
        A a = new A();
        System.out.println("public = " + a.pub);
        System.out.println("protected = " + a.pro);
        System.out.println("default = " + a.def);
        // System.out.println(a.pri); // error: pri has private access in A
        System.out.println("private (via public getter) = " + a.getPri());
    }
} // END OF FILE

