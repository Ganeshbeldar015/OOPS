import java.util.Scanner;

class Book {
    String title;
    String author;
    boolean isIssued;

    static int totalBooks = 0; // static field

    // Constructor
    Book(String t, String a) {
        title = t;
        author = a;
        isIssued = false;
        totalBooks++;
    }

    // Issue book
    void issueBook() {
        if (!isIssued) {
            isIssued = true;
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book already issued.");
        }
    }

    // Return book
    void returnBook() {
        if (isIssued) {
            isIssued = false;
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book was not issued.");
        }
    }

    // Display book details
    void display() {
        System.out.println("Title: " + title + ", Author: " + author +
                ", Status: " + (isIssued ? "Issued" : "Available"));
    }

    // Static method
    static void showTotalBooks() {
        System.out.println("Total Books: " + totalBooks);
    }
}

public class LibrarySystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book[] library = new Book[10];
        int count = 0;
        int choice;

        do {
            System.out.println("\n--- LIBRARY MENU ---");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Total Books");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    library[count] = new Book(title, author);
                    count++;
                    break;

                case 2:
                    for (int i = 0; i < count; i++) {
                        System.out.print("Book " + (i + 1) + ": ");
                        library[i].display();
                    }
                    break;

                case 3:
                    System.out.print("Enter book number to issue: ");
                    int issueIndex = sc.nextInt();
                    if (issueIndex <= count)
                        library[issueIndex - 1].issueBook();
                    else
                        System.out.println("Invalid book number!");
                    break;

                case 4:
                    System.out.print("Enter book number to return: ");
                    int returnIndex = sc.nextInt();
                    if (returnIndex <= count)
                        library[returnIndex - 1].returnBook();
                    else
                        System.out.println("Invalid book number!");
                    break;

                case 5:
                    Book.showTotalBooks(); // static method call
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
