import java.sql.*;
class App{
    public static void main(String[] args){
    //url
    String url="jdbc:mysql://localhost:3306/stud_db";
    //Username
    String username="root";
    //password
    String password="roopa333";
    try{
    //establish connection
    Connection con=DriverManager.getConnection(url,username,password);
    System.out.println("Database connected");

    String query="INSERT INTO students values(?,?,?,?)";
    PreparedStatement ps=con.prepareStatement(query);
    ps.setInt(1,102);
    ps.setString(2,"saran");
    ps.setString(3,"EEE");
    ps.setInt(4,24);
    ps.executeUpdate();
    }catch(Exception e){
        System.out.println("Error !!!!!!!");
    }

    }
}