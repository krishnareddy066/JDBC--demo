import java.sql.*;

@SuppressWarnings("ALL")
public class PreparedStatementEx {

    private static final String url="jdbc:mysql://127.0.0.1:3307/mydb";
    private static final String username="root";
    private static final String password="root";

    //insert using the preparedstatement
    public static void insert(String Name, int Age, Double Marks){

        try(Connection connection= DriverManager.getConnection(url,username,password)){
            String query="INSERT INTO student(Name,Age,Marks) values (?,?,?)";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setString(1,Name);
            preparedStatement.setInt(2,Age);
            preparedStatement.setDouble(3,Marks);
            int rowsAffected=preparedStatement.executeUpdate();
            if(rowsAffected>0){
                System.out.println("successfully inserted ");
            }else{
                System.out.println("insertion failed");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //retrieving using the prepared statement interface
    public static void retrieve(int ID){
        try(Connection connection=DriverManager.getConnection(url,username,password)){
            String query="select Name from student where ID= ?";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,ID);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                System.out.println("Name of the student: "+resultSet.getString("Name"));
            }else{
                System.out.println("Name not found");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //updating using the prepared statement

    public static void update(int id, double marks){

        try(Connection connection=DriverManager.getConnection(url,username,password)){
            String query="UPDATE student SET Marks= ? where ID= ?";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setDouble(1,marks);
            preparedStatement.setInt(2,id);
            int rowsAffected=preparedStatement.executeUpdate();
            if(rowsAffected>0){
                System.out.println("update completed successfully");
            }else{
                System.out.println("update failed");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    //Delete using the prepared statement

    public static void delete(int id){

        try(Connection connection=DriverManager.getConnection(url,username,password)){
            String query="DELETE FROM student WHERE ID=?";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            int rowsAffected=preparedStatement.executeUpdate();
            if(rowsAffected>0){
                System.out.println("Deleted successfully");
            }else{
                System.out.println("Deletion failed");
            }

    }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {

        insert("prabhas",22,80.8);
        retrieve(5);
        update(3,91.11);
        delete(5);
    }
}

