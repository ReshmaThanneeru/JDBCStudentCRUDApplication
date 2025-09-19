import java.sql.*;
import java.util.Scanner;

public class Update {
    public static void main(String[] args) {
        Connection connection;
        Statement statement;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection("jdbc:mysql://locallhost:3306/StudentData","root","root");
            statement=connection.createStatement();
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the Which student id u want to update:");
            int id=sc.nextInt();
            System.out.println("Enter the updated name:");
            String updatedName=sc.next();
            System.out.println("Enter the updated email:");
            String updatedEmail=sc.next();
            System.out.println("Enter the updated age");
            int updatedAge=sc.nextInt();
            System.out.println("Enter the updated course");
            String updatedCourse=sc.next();
            String updatedQuery="update studentData set studName='"+updatedName+"',email='"+updatedEmail+"',age='"+updatedAge+"',course='"+updatedCourse+"' WHERE studId='"+id+"'";
            int rowsUpdated=statement.executeUpdate(updatedQuery);
            System.out.println(rowsUpdated>0?"Updated Successfully":"Not such student found");
            ResultSet rs=statement.executeQuery("SELECT *from StudentData");
            while (rs.next()){
                id=rs.getInt("studid");
                updatedName=rs.getString("studName");
                updatedEmail= rs.getString("email");
                updatedAge=rs.getInt("age");
                updatedCourse=rs.getString("course");
                System.out.println("Updated Student Id:"+id+",Name"+updatedName+",Email"+updatedEmail+",Age"+updatedAge+",Course"+updatedCourse+"");
            }
            statement.close();
            connection.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
