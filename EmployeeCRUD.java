import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/company";
    static final String USER = "root";
    static final String PASS = "root"; // change if needed

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASS);
            int choice;

            do {
                System.out.println("\n--- EMPLOYEE MENU ---");
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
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

                        System.out.print("Enter Salary: ");
                        double salary = sc.nextDouble();

                        String insert = "INSERT INTO employee VALUES (?, ?, ?)";
                        PreparedStatement ps1 = con.prepareStatement(insert);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setDouble(3, salary);

                        ps1.executeUpdate();
                        System.out.println("✔ Employee Added!");
                        break;

                    case 2:
                        String select = "SELECT * FROM employee";
                        PreparedStatement ps2 = con.prepareStatement(select);
                        ResultSet rs = ps2.executeQuery();

                        System.out.println("\nID\tName\tSalary");
                        while (rs.next()) {
                            System.out.println(
                                rs.getInt("id") + "\t" +
                                rs.getString("name") + "\t" +
                                rs.getDouble("salary")
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID to update: ");
                        int uid = sc.nextInt();

                        System.out.print("Enter new salary: ");
                        double newSal = sc.nextDouble();

                        String update = "UPDATE employee SET salary=? WHERE id=?";
                        PreparedStatement ps3 = con.prepareStatement(update);

                        ps3.setDouble(1, newSal);
                        ps3.setInt(2, uid);

                        int rows = ps3.executeUpdate();
                        if (rows > 0)
                            System.out.println("✔ Updated!");
                        else
                            System.out.println("❌ ID not found!");
                        break;

                    case 4:
                        System.out.print("Enter ID to delete: ");
                        int did = sc.nextInt();

                        String delete = "DELETE FROM employee WHERE id=?";
                        PreparedStatement ps4 = con.prepareStatement(delete);

                        ps4.setInt(1, did);

                        int del = ps4.executeUpdate();
                        if (del > 0)
                            System.out.println("✔ Deleted!");
                        else
                            System.out.println("❌ ID not found!");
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

// CREATE DATABASE company;
// USE company;

// CREATE TABLE employee (
//     id INT PRIMARY KEY,
//     name VARCHAR(50) NOT NULL,
//     salary DOUBLE
// );