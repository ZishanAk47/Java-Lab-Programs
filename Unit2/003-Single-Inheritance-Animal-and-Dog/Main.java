class Animal {
    String name;

      void eat() {
          System.out.println(name + " is eating");
      }
}

class Dog extends Animal { // Dog IS-A Animal
    void bark() {
        System.out.println(name + " says Woof");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.name = "Tommy"; // field inherited from Animal
        d.eat(); // method inherited from Animal
        d.bark(); // Dog's own method
        Animal a = new Animal();
        a.name = "Generic animal";
        a.eat();
        // a.bark(); // error: cannot find symbol (Animal has no bark)
        System.out.println("d instanceof Animal: " + (d instanceof Animal));
    }
} // END OF PROGRAM