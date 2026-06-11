import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class BatchProcessingEx {

    private static final String url="jdbc:mysql://127.0.0.1:3307/mydb";
    private static final String username="root";
    private static final String password="root";


    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        try(Connection connection= DriverManager.getConnection(url,username,password)){
            String query="INSERT INTO student(Name,Age,Marks) Values(?,?,?)";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            while(true){
                System.out.print("enter Name: ");
                String Name=sc.next();
                System.out.print("enter Age: ");
                int Age=sc.nextInt();
                System.out.print("enter Marks: ");
                double Marks=sc.nextDouble();
                preparedStatement.setString(1,Name);
                preparedStatement.setInt(2,Age);
                preparedStatement.setDouble(3,Marks);
                System.out.print("Enter more Data (Y/N): ");
                String choice=sc.next();
                preparedStatement.addBatch();
                if(choice.toUpperCase().equals("N")){
                    break;
                }
            }
            int arr[]= preparedStatement.executeBatch();

            for (int i = 0; i < arr.length; i++) {
                if(arr[i]==0){
                    System.out.println("query: "+i+" is not executed");
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
