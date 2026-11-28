import java.sql.*;

public class CustomerPurchaseReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/shopping_db";
        String user = "root";
        String password = "roopa333";

        try {

           
            Connection con = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Database Connected Successfully!");

   
            System.out.println("\n--- CUSTOMER PURCHASE DETAILS ---");

            String sql =
                "SELECT c.customer_name, p.product_name, " +
                "o.quantity, (p.price * o.quantity) AS total_amount " +
                "FROM customers c " +
                "INNER JOIN orders o ON c.customer_id = o.customer_id " +
                "INNER JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                    "Customer: " + rs.getString("customer_name") +
                    " | Product: " + rs.getString("product_name") +
                    " | Quantity: " + rs.getInt("quantity") +
                    " | Total Amount: " + rs.getDouble("total_amount")
                );
            }

    
            System.out.println("\n--- ALL CUSTOMERS ---");

            sql =
                "SELECT c.customer_id, c.customer_name, " +
                "p.product_name " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "LEFT JOIN products p ON o.product_id = p.product_id";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                    "Customer ID: " + rs.getInt("customer_id") +
                    " | Name: " + rs.getString("customer_name") +
                    " | Product: " + rs.getString("product_name")
                );
            }

            System.out.println("\n--- TOTAL ORDERS PER CUSTOMER ---");

            sql =
                "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                "FROM customers c " +
                "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.customer_id, c.customer_name";

            ps = con.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                    "Customer: " + rs.getString("customer_name") +
                    " | Total Orders: " + rs.getInt("total_orders")
                );
            }


            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}