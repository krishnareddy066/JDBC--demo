import java.sql.*;
public class Main {

    private static final String url="jdbc:mysql://127.0.0.1:3307/mydb";
    private static final String username="root";
    private static final String password="root";

    public static void retrive(){
        try{
            Connection connection= DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
            String query="select * from student";
            ResultSet resultset=statement.executeQuery(query);

            while(resultset.next()){
                int id=resultset.getInt("ID");
                String name=resultset.getString("Name");
                int age=resultset.getInt("Age");
                int marks=resultset.getInt("Marks");
                System.out.println("ID :"+id);
                System.out.println("Name: "+name);
                System.out.println("Age: "+age);
                System.out.println("Marks: "+marks);
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void insert(String name, int Age, double Marks){
        try{
            Connection connection=DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
           //%s - string format, %d - decimal integer, %f - floating decimal
            String query=String.format("Insert into student(Name,Age,Marks) values('%s',%d,%f)",name,Age,Marks);
            int rowsAffected=statement.executeUpdate(query);
            if(rowsAffected>0){
                System.out.println("values inserted successfully: "+rowsAffected);
            }else{
                System.out.println("failed to insert");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void update(){
        try{
            Connection connection= DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
            String  query=String.format("UPDATE student SET Marks=%f where ID=%d",70.5,1);
            int rowsAffected =statement.executeUpdate(query);
            if(rowsAffected >0){
                System.out.println("update operation is completed");
            }
            else{
                System.out.println("update operation is failed");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }


    }
    public static void delete(int id){
        try{
            Connection connection=DriverManager.getConnection(url,username,password);
            Statement statement=connection.createStatement();
            String query=String.format("DELETE from student where ID=%d",id);
            int rowsAffected=statement.executeUpdate(query);
            if(rowsAffected>0){
                System.out.println("rows deleted");
            }else{
                System.out.println("deletion failed");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            e.printStackTrace();
        }
       delete(4);

    }
}