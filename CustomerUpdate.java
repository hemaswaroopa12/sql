
import java.sql.*;
import java.util.Scanner;

public class CustomerUpdate {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/CustomerDB";
        String username = "root";
        String password = "roopa333";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");


            System.out.print("Enter Customer ID: ");
            int customerId = sc.nextInt();

            String searchQuery =
                "SELECT * FROM customers WHERE customer_id = ?";

            PreparedStatement ps1 =
                con.prepareStatement(searchQuery);

            ps1.setInt(1, customerId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                System.out.println("\nExisting Customer Details:");

                System.out.println("Customer ID: " +
                    rs.getInt("customer_id"));

                System.out.println("Customer Name: " +
                    rs.getString("customer_name"));

                System.out.println("Existing Email: " +
                    rs.getString("email"));

                System.out.println("Existing Phone: " +
                    rs.getString("phone"));

                sc.nextLine();

                System.out.print("\nEnter New Email: ");
                String newEmail = sc.nextLine();

                System.out.print("Enter New Phone Number: ");
                String newPhone = sc.nextLine();

    
                String updateQuery =
                    "UPDATE customers SET email = ?, phone = ? " +
                    "WHERE customer_id = ?";

                PreparedStatement ps2 =
                    con.prepareStatement(updateQuery);

                ps2.setString(1, newEmail);
                ps2.setString(2, newPhone);
                ps2.setInt(3, customerId);

                int row = ps2.executeUpdate();

                if (row > 0) {

                    System.out.println(
                        "\nCustomer Details Updated Successfully!"
                    );

             
                    String updatedQuery =
                        "SELECT * FROM customers WHERE customer_id = ?";

                    PreparedStatement ps3 =
                        con.prepareStatement(updatedQuery);

                    ps3.setInt(1, customerId);

                    ResultSet rs2 = ps3.executeQuery();

                    if (rs2.next()) {

                        System.out.println("\nUpdated Customer Details:");

                        System.out.println("Customer ID: " +
                            rs2.getInt("customer_id"));

                        System.out.println("Customer Name: " +
                            rs2.getString("customer_name"));

                        System.out.println("New Email: " +
                            rs2.getString("email"));

                        System.out.println("New Phone: " +
                            rs2.getString("phone"));
                    }

                    rs2.close();
                    ps3.close();
                }

                ps2.close();

            } else {

                System.out.println("Customer ID Not Found!");

            }

            rs.close();
            ps1.close();

            con.close();
            sc.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
