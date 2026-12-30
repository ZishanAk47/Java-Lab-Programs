class Resource implements AutoCloseable {
    private final String name;

     Resource(String name) {
         this.name = name;
         System.out.println("open " + name);
     }

     void use() {
         System.out.println("use " + name);
     }

     @Override
     public void close() {
         System.out.println("close " + name);
     }
}

public class Main {
    public static void main(String[] args) {
        try (Resource db = new Resource("database"); Resource file = new Resource("file")) {
            db.use();
            file.use();
        }
        System.out.println("---");
        try (Resource r = new Resource("network")) {
            r.use();
            throw new IllegalStateException("connection lost");
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage() + " (resource already closed)");
        }
    }
} // END OF PROGRAM