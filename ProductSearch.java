
import java.sql.*;
import java.util.Scanner;

public class ProductSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/EcommerceDB";
        String username = "root";
        String password = "roopa333";

        try {

         
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

           
            System.out.print("Enter Minimum Price: ");
            double minPrice = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double maxPrice = sc.nextDouble();

            if (minPrice < 0 || maxPrice < 0 || minPrice > maxPrice) {
                System.out.println("Please enter a valid price range.");
            } else {

             
                String query =
                    "SELECT product_name, price FROM products " +
                    "WHERE price BETWEEN ? AND ?";

                PreparedStatement ps = con.prepareStatement(query);

             
                ps.setDouble(1, minPrice);
                ps.setDouble(2, maxPrice);

                ResultSet rs = ps.executeQuery();

                boolean found = false;

                System.out.println("\nProducts Available in Your Budget:");
               

                while (rs.next()) {

                    found = true;

                    System.out.println(
                        "Product Name: " +
                        rs.getString("product_name")
                    );

                    System.out.println(
                        "Price: Rs. " +
                        rs.getDouble("price")
                    );

                   
                }

             
                if (!found) {
                    System.out.println(
                        "No products available in this price range."
                    );
                }

                rs.close();
                ps.close();
            }

            con.close();
            sc.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
