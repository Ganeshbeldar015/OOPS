// Abstract class
abstract class Vehicle {

    // Abstract method
    abstract void start();

    // Normal method
    void fuel() {
        System.out.println("Vehicle uses fuel");
    }
}

// Subclass
class Car extends Vehicle {

    // Implementing abstract method
    void start() {
        System.out.println("Car starts with key or button");
    }
}

public class abstract_class {
    public static void main(String[] args) {

        Vehicle v = new Car(); // abstract reference

        v.start(); // implemented method
        v.fuel();  // inherited method
    }
}