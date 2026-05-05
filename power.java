class OverloadDemo {

    // Power method for int
    void power(int a, int b) {
        System.out.println("Power (int): " + Math.pow(a, b));
    }

    // Power method for double
    void power(double a, double b) {
        System.out.println("Power (double): " + Math.pow(a, b));
    }

    // Absolute method for int
    void absolute(int a) {
        System.out.println("Absolute (int): " + Math.abs(a));
    }

    // Absolute method for double
    void absolute(double a) {
        System.out.println("Absolute (double): " + Math.abs(a));
    }
}

public class power {
    public static void main(String[] args) {

        OverloadDemo obj = new OverloadDemo();

        obj.power(2, 3);        // int
        obj.power(2.5, 2.0);   // double

        obj.absolute(-10);     // int
        obj.absolute(-5.75);   // double    
    }
}