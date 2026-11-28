
import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/EmployeeDB";
        String username = "root";
        String password = "roopa333";

        try {

          
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n EMPLOYEE DEPARTMENT REPORT ");
                System.out.println("1. Display Employees by Department");
                System.out.println("2. Count Employees in Each Department");
                System.out.println("3. Calculate Average Salary");
                System.out.println("4. Display Employees Above Department Average");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Department Name: ");
                        String dept = sc.nextLine();

                        String query =
                            "SELECT * FROM employees WHERE department = ?";

                        PreparedStatement ps =
                            con.prepareStatement(query);

                        ps.setString(1, dept);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        System.out.println("\nEmployees in " + dept + " Department:");

                        while (rs.next()) {

                            found = true;

                            System.out.println(
                                rs.getInt("employee_id") + " " +
                                rs.getString("employee_name") + " " +
                                rs.getString("department") + " " +
                                rs.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No Employees Found!");
                        }

                        rs.close();
                        ps.close();

                        break;

                   
                    case 2:

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "SELECT department, COUNT(*) AS total " +
                            "FROM employees GROUP BY department"
                        );

                        System.out.println("\nDepartment-wise Employee Count:");

                        while (rs1.next()) {

                            System.out.println(
                                rs1.getString("department") +
                                " : " +
                                rs1.getInt("total")
                            );
                        }

                        rs1.close();
                        st1.close();

                        break;

                 
                    case 3:

                        Statement st2 = con.createStatement();

                        ResultSet rs2 = st2.executeQuery(
                            "SELECT AVG(salary) AS average_salary " +
                            "FROM employees"
                        );

                        if (rs2.next()) {

                            System.out.println(
                                "Average Salary: " +
                                rs2.getDouble("average_salary")
                            );
                        }

                        rs2.close();
                        st2.close();

                        break;

                  
                    case 4:

                        String avgQuery =
                            "SELECT * FROM employees e " +
                            "WHERE salary > (" +
                            "SELECT AVG(salary) FROM employees " +
                            "WHERE department = e.department)";

                        Statement st3 = con.createStatement();

                        ResultSet rs3 = st3.executeQuery(avgQuery);

                        System.out.println(
                            "\nEmployees Above Department Average Salary:"
                        );

                        while (rs3.next()) {

                            System.out.println(
                                rs3.getInt("employee_id") + " " +
                                rs3.getString("employee_name") + " " +
                                rs3.getString("department") + " " +
                                rs3.getDouble("salary")
                            );
                        }

                        rs3.close();
                        st3.close();

                        break;

                    case 5:

                        System.out.println("Exiting Program...");
                        break;

                    default:

                        System.out.println("Invalid Choice!");

                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
