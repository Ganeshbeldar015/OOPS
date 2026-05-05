// Interface
interface Shape {
    void draw();
}

// Class 1
class Circle implements Shape {
    public void draw() {
        System.out.println("Drawing Circle");
    }
}

// Class 2
class Rectangle implements Shape {
    public void draw() {
        System.out.println("Drawing Rectangle");
    }
}

// Class 3
class Triangle implements Shape {
    public void draw() {
        System.out.println("Drawing Triangle");
    }
}

public class polymorphism {
    public static void main(String[] args) {

        Shape s; // interface reference

        // Polymorphism
        s = new Circle();
        s.draw();

        s = new Rectangle();
        s.draw();

        s = new Triangle();
        s.draw();
    }
}