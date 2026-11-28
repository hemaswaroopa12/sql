
import java.sql.*;
import java.util.Scanner;

public class ElectricityBilling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/ElectricityBoard";
        String username = "root";
        String password = "roopa333";

        try {
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {
                System.out.println("\n===== ELECTRICITY BILL MANAGEMENT =====");
                System.out.println("1. Insert Electricity Bill");
                System.out.println("2. Display All Bills");
                System.out.println("3. Search Bill by ID");
                System.out.println("4. Display Unpaid Bills");
                System.out.println("5. Customers Consumed More Than 200 Units");
                System.out.println("6. Update Payment Status");
                System.out.println("7. Total Amount of Unpaid Bills");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    
                    case 1:

                        System.out.print("Enter Bill ID: ");
                        int id = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Customer Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Units Consumed: ");
                        int units = sc.nextInt();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();

                        sc.nextLine();

                        System.out.print("Enter Payment Status (Paid/Unpaid): ");
                        String status = sc.nextLine();

                        String insertQuery =
                            "INSERT INTO electricity_bills VALUES (?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, id);
                        ps1.setString(2, name);
                        ps1.setInt(3, units);
                        ps1.setDouble(4, amount);
                        ps1.setString(5, status);

                        int row = ps1.executeUpdate();

                        if (row > 0) {
                            System.out.println("Bill Inserted Successfully!");
                        }

                        ps1.close();
                        break;

                   
                    case 2:

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "SELECT * FROM electricity_bills"
                        );

                        System.out.println("\nAll Electricity Bills:");

                        while (rs1.next()) {
                            System.out.println(
                                rs1.getInt("bill_id") + " " +
                                rs1.getString("customer_name") + " " +
                                rs1.getInt("units_consumed") + " " +
                                rs1.getDouble("amount") + " " +
                                rs1.getString("payment_status")
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 3:

                        System.out.print("Enter Bill ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM electricity_bills WHERE bill_id = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(searchQuery);

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {
                            System.out.println("\nBill Details:");

                            System.out.println("Bill ID: " +
                                rs2.getInt("bill_id"));

                            System.out.println("Customer Name: " +
                                rs2.getString("customer_name"));

                            System.out.println("Units Consumed: " +
                                rs2.getInt("units_consumed"));

                            System.out.println("Amount: " +
                                rs2.getDouble("amount"));

                            System.out.println("Payment Status: " +
                                rs2.getString("payment_status"));
                        } else {
                            System.out.println("Bill Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                  
                    case 4:

                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(
                            "SELECT * FROM electricity_bills " +
                            "WHERE payment_status = 'Unpaid'"
                        );

                        System.out.println("\nUnpaid Electricity Bills:");

                        while (rs3.next()) {
                            System.out.println(
                                rs3.getInt("bill_id") + " " +
                                rs3.getString("customer_name") + " " +
                                rs3.getDouble("amount")
                            );
                        }

                        rs3.close();
                        st2.close();
                        break;

                   
                    case 5:

                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(
                            "SELECT * FROM electricity_bills " +
                            "WHERE units_consumed > 200"
                        );

                        System.out.println(
                            "\nCustomers Consuming More Than 200 Units:"
                        );

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("bill_id") + " " +
                                rs4.getString("customer_name") + " " +
                                rs4.getInt("units_consumed")
                            );
                        }

                        rs4.close();
                        st3.close();
                        break;

                   
                    case 6:

                        System.out.print("Enter Bill ID: ");
                        int updateId = sc.nextInt();

                        String updateQuery =
                            "UPDATE electricity_bills " +
                            "SET payment_status = 'Paid' WHERE bill_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(updateQuery);

                        ps3.setInt(1, updateId);

                        int updated = ps3.executeUpdate();

                        if (updated > 0) {
                            System.out.println(
                                "Payment Status Updated Successfully!"
                            );
                        } else {
                            System.out.println("Bill ID Not Found!");
                        }

                        ps3.close();
                        break;

                    case 7:

                        Statement st4 = con.createStatement();

                        ResultSet rs5 = st4.executeQuery(
                            "SELECT SUM(amount) AS total " +
                            "FROM electricity_bills " +
                            "WHERE payment_status = 'Unpaid'"
                        );

                        if (rs5.next()) {
                            System.out.println(
                                "Total Unpaid Amount: " +
                                rs5.getDouble("total")
                            );
                        }

                        rs5.close();
                        st4.close();
                        break;

                    case 8:
                        System.out.println("Exiting Program...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 8);

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
