class Product {
    String name;
    double price;
    int qty;

     Product() {
         this("Unnamed"); // calls Product(String)
         System.out.println("Product() finished");
     }

     Product(String name) {
         this(name, 0.0, 0); // calls Product(String, double, int)
         System.out.println("Product(String) finished");
     }

     Product(String name, double price, int qty) {
         this.name = name;
         this.price = price;
         this.qty = qty;
         System.out.println("Product(String, double, int) finished");
     }

     void show() {
         System.out.println("-> " + name + ", price " + price + ", qty " + qty);
     }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("new Product():");
        new Product().show();
        System.out.println("new Product(\"Pen\"):");
        new Product("Pen").show();
        System.out.println("new Product(\"Laptop\", 55000, 2):");
        new Product("Laptop", 55000, 2).show();
    }
} // END OF PROGRAM