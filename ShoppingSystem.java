import java.util.Scanner;

class Item {
    String name;
    double price;
    int quantity;

    Item(String n, double p, int q) {
        name = n;
        price = p;
        quantity = q;
    }

    double getTotal() {
        return price * quantity;
    }
}

public class ShoppingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Item[] cart = new Item[10];
        int count = 0;
        int choice;
        double grandTotal = 0;

        do {
            System.out.println("\n--- ONLINE SHOP MENU ---");
            System.out.println("1. Add Item");
            System.out.println("2. View Cart");
            System.out.println("3. Checkout");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine()); // may throw NumberFormatException

                switch (choice) {

                    case 1:
                        System.out.print("Enter item name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter price: ");
                        double price = Double.parseDouble(sc.nextLine());

                        System.out.print("Enter quantity: ");
                        int qty = Integer.parseInt(sc.nextLine());

                        if (price < 0 || qty < 0) {
                            throw new ArithmeticException("Invalid values!");
                        }

                        cart[count++] = new Item(name, price, qty);
                        System.out.println("Item added to cart!");
                        break;

                    case 2:
                        grandTotal = 0;
                        System.out.println("\n--- CART ---");
                        for (int i = 0; i < count; i++) {
                            System.out.println(cart[i].name + " - " +
                                    cart[i].price + " x " +
                                    cart[i].quantity + " = " +
                                    cart[i].getTotal());
                            grandTotal += cart[i].getTotal();
                        }
                        System.out.println("Total = " + grandTotal);
                        break;

                    case 3:
                        System.out.println("Processing payment...");
                        if (grandTotal == 0) {
                            throw new ArithmeticException("Cart is empty!");
                        }
                        System.out.println("Payment Successful!");
                        System.out.println("Final Amount: " + grandTotal);
                        break;

                    case 4:
                        System.out.println("Thank you for shopping!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input! Enter numeric values.");

            } catch (ArithmeticException e) {
                System.out.println("❌ Error: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("❌ Unexpected error!");

            } finally {
                System.out.println("✔ Operation completed.");
            }

        } while (true);
    }
}