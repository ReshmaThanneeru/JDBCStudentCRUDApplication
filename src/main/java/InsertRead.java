import java.sql.*;
import java.util.Scanner;

public class InsertRead {
    public static void main(String[] args) {
        Connection connection;
        Statement statement;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/Student","root","root");
            statement=connection.createStatement();
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the Student Id:");
            int studId=sc.nextInt();
            System.out.println("Enter the Student Name:");
            String studName=sc.next();
            System.out.println("Enter the email:");
            String email=sc.next();
            System.out.println("Enter the age:");
            int age=sc.nextInt();
            System.out.println("Enter the course");
            String course=sc.next();
            String insertQuery="Insert into StudentData(studId,studname,email,age,course)values('"+studId+"','"+studName+"','"+email+"','"+age+"','"+course+"')";
            int rowsEffected=statement.executeUpdate(insertQuery);
            if(rowsEffected>0) System.out.println("Row inserted successfully");
            else System.out.println("Not inserted Successfully");
            ResultSet rs=statement.executeQuery("Select *from Studentdata");
            while (rs.next()){
                studId=rs.getInt("studId");
                studName=rs.getString("studName");
                email=rs.getString("email");
                age=rs.getInt("age");
                course=rs.getString("course");
                System.out.println("Student id:"+studId+",Name:"+studName+",Email"+email+",Age:"+age+",Course:"+course);
            }
            statement.close();
            connection.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
