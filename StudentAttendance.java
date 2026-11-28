
import java.sql.*;
import java.util.Scanner;

public class StudentAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/StudentAttendance";
        String username = "root";
        String password = "roopa333";

        try {

            
            Connection con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

            int choice;

            do {

                System.out.println("\n===== STUDENT ATTENDANCE MANAGEMENT =====");
                System.out.println("1. Insert Attendance Details");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance by Student ID");
                System.out.println("4. Calculate Attendance Percentage");
                System.out.println("5. Update Attendance After New Class");
                System.out.println("6. Students Below 75% Attendance");
                System.out.println("7. Students Above 90% Attendance");
                System.out.println("8. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                 
                    case 1:

                        System.out.print("Enter Attendance ID: ");
                        int attendanceId = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Total Classes: ");
                        int total = sc.nextInt();

                        System.out.print("Enter Attended Classes: ");
                        int attended = sc.nextInt();

                        if (total <= 0 || attended < 0 || attended > total) {
                            System.out.println("Invalid attendance details!");
                            break;
                        }

                        double percentage =
                            (attended * 100.0) / total;

                        String insertQuery =
                            "INSERT INTO attendance VALUES (?, ?, ?, ?, ?, ?)";

                        PreparedStatement ps1 =
                            con.prepareStatement(insertQuery);

                        ps1.setInt(1, attendanceId);
                        ps1.setInt(2, studentId);
                        ps1.setString(3, name);
                        ps1.setInt(4, total);
                        ps1.setInt(5, attended);
                        ps1.setDouble(6, percentage);

                        int row = ps1.executeUpdate();

                        if (row > 0) {
                            System.out.println("Attendance Inserted Successfully!");
                            System.out.println("Attendance Percentage: " +
                                percentage + "%");
                        }

                        ps1.close();
                        break;

                
                    case 2:

                        Statement st1 = con.createStatement();

                        ResultSet rs1 = st1.executeQuery(
                            "SELECT * FROM attendance"
                        );

                        System.out.println("\nAll Attendance Records:");

                        while (rs1.next()) {

                            System.out.println(
                                rs1.getInt("attendance_id") + " " +
                                rs1.getInt("student_id") + " " +
                                rs1.getString("student_name") + " " +
                                rs1.getInt("total_classes") + " " +
                                rs1.getInt("attended_classes") + " " +
                                rs1.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs1.close();
                        st1.close();
                        break;

                    case 3:

                        System.out.print("Enter Student ID: ");
                        int searchId = sc.nextInt();

                        String searchQuery =
                            "SELECT * FROM attendance WHERE student_id = ?";

                        PreparedStatement ps2 =
                            con.prepareStatement(searchQuery);

                        ps2.setInt(1, searchId);

                        ResultSet rs2 = ps2.executeQuery();

                        if (rs2.next()) {

                            System.out.println("\nStudent Attendance Details:");

                            System.out.println("Student ID: " +
                                rs2.getInt("student_id"));

                            System.out.println("Student Name: " +
                                rs2.getString("student_name"));

                            System.out.println("Total Classes: " +
                                rs2.getInt("total_classes"));

                            System.out.println("Attended Classes: " +
                                rs2.getInt("attended_classes"));

                            System.out.println("Attendance Percentage: " +
                                rs2.getDouble("attendance_percentage") + "%");

                        } else {
                            System.out.println("Student ID Not Found!");
                        }

                        rs2.close();
                        ps2.close();
                        break;

                    case 4:

                        System.out.print("Enter Student ID: ");
                        int calculateId = sc.nextInt();

                        String calculateQuery =
                            "SELECT student_name, total_classes, attended_classes " +
                            "FROM attendance WHERE student_id = ?";

                        PreparedStatement ps3 =
                            con.prepareStatement(calculateQuery);

                        ps3.setInt(1, calculateId);

                        ResultSet rs3 = ps3.executeQuery();

                        if (rs3.next()) {

                            int totalClasses = rs3.getInt("total_classes");
                            int attendedClasses = rs3.getInt("attended_classes");

                            double percent =
                                (attendedClasses * 100.0) / totalClasses;

                            System.out.println("Student Name: " +
                                rs3.getString("student_name"));

                            System.out.println("Attendance Percentage: " +
                                percent + "%");

                        } else {
                            System.out.println("Student ID Not Found!");
                        }

                        rs3.close();
                        ps3.close();
                        break;

                    case 5:

                        System.out.print("Enter Student ID: ");
                        int updateId = sc.nextInt();

                        String updateQuery =
                            "UPDATE attendance SET " +
                            "total_classes = total_classes + 1, " +
                            "attended_classes = attended_classes + 1, " +
                            "attendance_percentage = " +
                            "(attended_classes + 1) * 100.0 / " +
                            "(total_classes + 1) " +
                            "WHERE student_id = ?";

                        PreparedStatement ps4 =
                            con.prepareStatement(updateQuery);

                        ps4.setInt(1, updateId);

                        int updated = ps4.executeUpdate();

                        if (updated > 0) {
                            System.out.println(
                                "Attendance Updated Successfully!"
                            );
                        } else {
                            System.out.println("Student ID Not Found!");
                        }

                        ps4.close();
                        break;

                
                    case 6:

                        Statement st2 = con.createStatement();

                        ResultSet rs4 = st2.executeQuery(
                            "SELECT * FROM attendance " +
                            "WHERE attendance_percentage < 75"
                        );

                        System.out.println("\nStudents Below 75% Attendance:");

                        while (rs4.next()) {

                            System.out.println(
                                rs4.getInt("student_id") + " " +
                                rs4.getString("student_name") + " " +
                                rs4.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs4.close();
                        st2.close();
                        break;

                    case 7:

                        Statement st3 = con.createStatement();

                        ResultSet rs5 = st3.executeQuery(
                            "SELECT * FROM attendance " +
                            "WHERE attendance_percentage > 90"
                        );

                        System.out.println("\nStudents Above 90% Attendance:");

                        while (rs5.next()) {

                            System.out.println(
                                rs5.getInt("student_id") + " " +
                                rs5.getString("student_name") + " " +
                                rs5.getDouble("attendance_percentage") + "%"
                            );
                        }

                        rs5.close();
                        st3.close();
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
