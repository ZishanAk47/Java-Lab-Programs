class Animal {
    void sound() {
        System.out.println("Some sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof");
    }

     void fetch() {
         System.out.println("Dog fetches the ball");
     }
}

class Cat extends Animal {
    @Override
    void sound() {
        System.out.println("Meow");
    }
}

public class Main {
    public static void main(String[] args) {
        Animal[] pets = {new Dog(), new Cat()}; // upcasting
        for (Animal a : pets) {
            a.sound(); // dynamic binding
            if (a instanceof Dog) {
                Dog d = (Dog) a; // downcasting, safe after the check
                d.fetch();
            } else {
                System.out.println("Not a Dog, so no fetch()");
            }
        }
        try {
            Dog wrong = (Dog) pets[1]; // pets[1] is a Cat
            wrong.fetch();
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: a Cat cannot be cast to Dog");
        }
    }
} // END OF PROGRAM