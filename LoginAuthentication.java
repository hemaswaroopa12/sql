
import java.sql.*;
import java.util.Scanner;

public class LoginAuthentication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/LoginDB";
        String username = "root";
        String password = "roopa333";

        try {

            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n===== LOGIN AUTHENTICATION SYSTEM =====");
                System.out.println("1. User Registration");
                System.out.println("2. User Login");
                System.out.println("3. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

           
                    case 1:

                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String pass = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        String insertQuery =
                            "INSERT INTO users(username, password, email) " +
                            "VALUES (?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setString(1, name);
                        ps1.setString(2, pass);
                        ps1.setString(3, email);

                        int row = ps1.executeUpdate();

                        if (row > 0) {
                            System.out.println(
                                "Registration Successful!"
                            );
                        }

                        ps1.close();
                        break;

            
                    case 2:

                        sc.nextLine();

                        System.out.print("Enter Username: ");
                        String loginName = sc.nextLine();

                        System.out.print("Enter Password: ");
                        String loginPass = sc.nextLine();

                        String selectQuery =
                            "SELECT * FROM users " +
                            "WHERE username = ? AND password = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(selectQuery);

                        ps2.setString(1, loginName);
                        ps2.setString(2, loginPass);

                        ResultSet rs = ps2.executeQuery();

                        if (rs.next()) {

                            System.out.println(
                                "Login Successful! Welcome " + loginName
                            );

                        } else {

                            System.out.println(
                                "Invalid Username or Password!"
                            );
                        }

                        rs.close();
                        ps2.close();
                        break;

            
                    case 3:

                        System.out.println("Exiting Program...");
                        break;

                    default:

                        System.out.println("Invalid Choice!");
                }

            } while (choice != 3);

            con.close();
            sc.close();

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}

