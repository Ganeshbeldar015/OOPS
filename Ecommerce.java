

import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    // Default Constructor
    Product() {
        name = "Unknown";
        price = 0;
        quantity = 0;
    }

    // Parameterized Constructor
    Product(String n, double p, int q) {
        name = n;
        price = p;
        quantity = q;
    }

    // Method to calculate total price of product
    double getTotal() {
        return price * quantity;
    }
}

public class Ecommerce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Product p1 = new Product("Laptop", 50000, 1); // predefined product
        Product p2 = new Product(); // user input product

        System.out.println("Enter Product Name:");
        p2.name = sc.nextLine();

        System.out.println("Enter Price:");
        p2.price = sc.nextDouble();

        System.out.println("Enter Quantity:");
        p2.quantity = sc.nextInt();

        double total1 = p1.getTotal();
        double total2 = p2.getTotal();

        double grandTotal = total1 + total2;
        double discount = 0;

        // Discount logic
        if (grandTotal > 50000) {
            discount = grandTotal * 0.10; // 10% discount
        } else if (grandTotal > 20000) {
            discount = grandTotal * 0.05; // 5% discount
        }

        double finalAmount = grandTotal - discount;

        // Invoice display
        System.out.println("\n------ INVOICE ------");
        System.out.println("Product\tPrice\tQty\tTotal");

        System.out.println(p1.name + "\t" + p1.price + "\t" + p1.quantity + "\t" + total1);
        System.out.println(p2.name + "\t" + p2.price + "\t" + p2.quantity + "\t" + total2);

        System.out.println("---------------------------");
        System.out.println("Grand Total: " + grandTotal);
        System.out.println("Discount: " + discount);
        System.out.println("Final Amount: " + finalAmount);

        sc.close();
    }
}