class Product {
    String name;
    double price;

    Product() { // no-argument constructor
        name = "Unknown";
        price = 0;
        System.out.println("No-argument constructor called");
    }

    Product(String name, double price) { // parameterized constructor
        this.name = name; // this.name is the field
        this.price = price;
        System.out.println("Parameterized constructor called");
    }

    void show() {
        System.out.println(name + " costs Rs " + price);
    }
}

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product();
        Product p2 = new Product("Pen", 25.5);
        p1.show();
        p2.show();
    }
} // END OF PROGRAM