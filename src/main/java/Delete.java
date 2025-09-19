import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Delete {
    public static void main(String[] args) {
        Connection connection=null;
        Statement statement=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection= DriverManager.getConnection("jdbc:mysql://localhost:3306/Student","root","root");
            statement= connection.createStatement();
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter the StudId you want to delete");
            int id=sc.nextInt();
            String deleteQuery="delete from studentdata where studId="+id;
            int rowsEffected=statement.executeUpdate(deleteQuery);
            if(rowsEffected>0){
                System.out.println("Deleted successfully");
            }else System.out.println("Something going wrong...");
            statement.close();
            connection.close();

        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
