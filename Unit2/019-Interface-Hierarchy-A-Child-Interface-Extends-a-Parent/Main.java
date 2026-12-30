interface Vehicle {
    void start();

     void stop();
}

interface Car extends Vehicle { // inherits start() and stop()
    void openSunroof();
}

class Sedan implements Car {
    public void start() {
        System.out.println("Sedan engine started");
    }

     public void stop() {
         System.out.println("Sedan stopped");
     }

     public void openSunroof() {
         System.out.println("Sunroof opened");
     }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Sedan();
        c.start();
        c.openSunroof();
        c.stop();
        Vehicle v = c; // a Car is also a Vehicle
        v.start();
        System.out.println("Sedan is a Vehicle? " + (v instanceof Vehicle));
    }
} // END OF PROGRAM