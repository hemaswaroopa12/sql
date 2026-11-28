import java.sql.*;
import java.util.Scanner;

public class SalesRevenueReport {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/retail_db";
        String user = "root";
        String password = "roopa333";

        try {
            Connection con = DriverManager.getConnection(
                url, user, password
            );

            System.out.println("Database Connected Successfully!");

            System.out.println("\n--- ALL SALES RECORDS ---");

            String sql = "SELECT * FROM sales";

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                System.out.println(
                    rs.getInt("sale_id") + " | " +
                    rs.getString("product_name") + " | " +
                    rs.getInt("quantity") + " | " +
                    rs.getDouble("amount") + " | " +
                    rs.getDate("sale_date")
                );
            }

     
            sql = "SELECT SUM(amount) AS total_revenue FROM sales";

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("\nTotal Revenue: " +
                    rs.getDouble("total_revenue"));
            }

            sql = "SELECT AVG(amount) AS average_sales FROM sales";

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Average Sales Amount: " +
                    rs.getDouble("average_sales"));
            }


            sql = "SELECT MAX(amount) AS highest_sales FROM sales";

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Highest Sales Amount: " +
                    rs.getDouble("highest_sales"));
            }
            sql = "SELECT MIN(amount) AS lowest_sales FROM sales";

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Lowest Sales Amount: " +
                    rs.getDouble("lowest_sales"));
            }

            sql = "SELECT COUNT(*) AS total_transactions FROM sales";

            rs = stmt.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Total Transactions: " +
                    rs.getInt("total_transactions"));
            }

            Scanner sc = new Scanner(System.in);

            System.out.print("\nEnter date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            sql = "SELECT * FROM sales WHERE sale_date = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDate(1, Date.valueOf(date));

            rs = ps.executeQuery();

            System.out.println("\n--- SALES ON " + date + " ---");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                    rs.getInt("sale_id") + " | " +
                    rs.getString("product_name") + " | " +
                    rs.getInt("quantity") + " | " +
                    rs.getDouble("amount") + " | " +
                    rs.getDate("sale_date")
                );
            }

            if (!found) {
                System.out.println("No sales found for this date.");
            }


            rs.close();
            ps.close();
            stmt.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}