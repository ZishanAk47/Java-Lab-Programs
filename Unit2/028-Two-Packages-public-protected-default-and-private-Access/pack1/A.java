package pack1;

public class A {
    public int pub = 1;
    protected int pro = 2;
    int def = 3; // default (package-private)
    private int pri = 4;

    public int getPri() {
        return pri; // private is reachable only inside A
    }
} // END OF FILE

