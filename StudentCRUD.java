import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/college";
    static final String USER = "root";
    static final String PASS = "Ganesh@1724"; // change if needed

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Load driver
           Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASS);
            con.setAutoCommit(false); // transaction

            int choice;

            do {
                System.out.println("\n--- STUDENT MENU ---");
                System.out.println("1. Insert");
                System.out.println("2. View");
                System.out.println("3. Update");
                System.out.println("4. Delete");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = sc.nextDouble();

                        String insertSQL = "INSERT INTO students VALUES (?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insertSQL);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setDouble(3, marks);

                        ps1.executeUpdate();
                        con.commit();

                        System.out.println("✔ Record Inserted!");
                        break;

                    case 2:
                        String selectSQL = "SELECT * FROM students";
                        PreparedStatement ps2 = con.prepareStatement(selectSQL);
                        ResultSet rs = ps2.executeQuery();

                        System.out.println("\nID\tName\tMarks");
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getDouble("marks")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID to update: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter new marks: ");
                        double newMarks = sc.nextDouble();

                        String updateSQL = "UPDATE students SET marks=? WHERE id=?";
                        PreparedStatement ps3 = con.prepareStatement(updateSQL);

                        ps3.setDouble(1, newMarks);
                        ps3.setInt(2, uid);

                        int rows = ps3.executeUpdate();
                        if (rows > 0) {
                            con.commit();
                            System.out.println("✔ Record Updated!");
                        } else {
                            System.out.println("❌ ID not found!");
                        }
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int did = sc.nextInt();

                        String deleteSQL = "DELETE FROM students WHERE id=?";
                        PreparedStatement ps4 = con.prepareStatement(deleteSQL);

                        ps4.setInt(1, did);

                        int del = ps4.executeUpdate();
                        if (del > 0) {
                            con.commit();
                            System.out.println("✔ Record Deleted!");
                        } else {
                            System.out.println("❌ ID not found!");
                        }
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

            con.close();

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        sc.close();
    }
}

// CREATE DATABASE college;

// USE college;

// CREATE TABLE students (
//     id INT PRIMARY KEY,
//     name VARCHAR(50),
//     marks DOUBLE
// );