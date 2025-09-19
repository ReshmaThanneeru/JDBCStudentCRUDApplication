import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentCRUD {
    public static void main(String[] args) {
        Connection connection;
        PreparedStatement preparedStatement;
        try{
            //Loading the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //connect to databases
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/Student","root","root");
            int choice;
            Scanner sc=new Scanner(System.in);
            do{
                //menu
                System.out.println("\n===Student Management System===");
                System.out.println("1.Insert Student");
                System.out.println("2.View All Student");
                System.out.println("3.Update Student by Student Id");
                System.out.println("4.Delete Student by Student Id");
                System.out.println("5.Exit");
                System.out.println("Enter your choice:");
                choice=sc.nextInt();
                switch (choice){
                    case 1://Insert
                        System.out.println("Enter Student Id:");
                        int studId=sc.nextInt();
                        System.out.println("Enter Student name:");
                        String studName=sc.next();
                        System.out.println("Enter Email:");
                        String email=sc.next();
                        System.out.println("Enter Age:");
                        int age=sc.nextInt();
                        System.out.println("Enter course:");
                        String course=sc.next();
                        String insertQuery="Insert into studentData(studId,studName,email,age,course) values(?,?,?,?,?)";
                        preparedStatement=connection.prepareStatement(insertQuery);
                        preparedStatement.setInt(1,studId);
                        preparedStatement.setString(2,studName);
                        preparedStatement.setString(3,email);
                        preparedStatement.setInt(4,age);
                        preparedStatement.setString(5,course);
                        int rowsaffected=preparedStatement.executeUpdate();
                        System.out.println(rowsaffected>0?"Inserted successfully":" Data is not inserted ");
                        break;
                    case 2://select
                        preparedStatement=connection.prepareStatement("SELECT *from StudentData");
                        ResultSet rs=preparedStatement.executeQuery();
                        while (rs.next()){
                            studId=rs.getInt("studid");
                            studName=rs.getString("studname");
                            email=rs.getString("email");
                            age=rs.getInt("age");
                            course=rs.getString("course");
                            System.out.println("Student Id="+studId+",Name="+studName+",Email="+email+",Age="+age+",course="+course);

                        }
                        break;
                    case 3://update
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
                        String updatedQuery="update studentData set studName=?,email=?,age=?,course=? WHERE studId=?";
                        preparedStatement = connection.prepareStatement(updatedQuery);
                        preparedStatement.setString(1, updatedName);
                        preparedStatement.setString(2, updatedEmail);
                        preparedStatement.setInt(3, updatedAge);
                        preparedStatement.setString(4, updatedCourse);
                        preparedStatement.setInt(5, id);  // bind studentId here
                        int rowsUpdated = preparedStatement.executeUpdate();
                        System.out.println(rowsUpdated > 0 ? "Updated Successfully" : "No student found with this Id");
                        break;
                    case 4://delete
                        System.out.println("Enter the StudId you want to delete");
                        int deleteId=sc.nextInt();
                        String deleteQuery="delete from studentdata where studId=?";
                        preparedStatement=connection.prepareStatement(deleteQuery);
                        preparedStatement.setInt(1,deleteId);
                        int deleterows=preparedStatement.executeUpdate();
                        if(deleterows>0){
                            System.out.println("Deleted successfully");
                        }else System.out.println("Something going wrong...");
                       break;

                    case 5://exit
                        System.out.println("Exiting...");
                        connection.close();
                        sc.close();
                        return;             // exits main method
                    default:
                        System.out.println("Invalid choice!");


                }
            }while (choice!=5);
        }catch (Exception e){
            throw new RuntimeException();
        }
    }
}
