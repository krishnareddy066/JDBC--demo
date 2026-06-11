import java.sql.*;
import java.util.Scanner;

public class TransactionHandlingEx {
    private static final String url="jdbc:mysql://localhost:3307/transaction";
    private static final String username="root";
    private static final String password="root";

    //for this I am using accounts table in the transaction database
    public static boolean isSufficient(Connection connection,int debit_Acc,double amount){

        try{
            String query="select Balance from accounts where Acc=?";
            PreparedStatement preparedStatement=connection.prepareStatement(query);
            preparedStatement.setInt(1,debit_Acc);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                double curr_bal=resultSet.getDouble("Balance");
                if(amount>curr_bal){
                    return false;
                }else{
                    return true;
                }
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
    public static void main(String[] args) {
        try(Connection connection= DriverManager.getConnection(url,username,password)){
            connection.setAutoCommit(false);
            String debitQuery="UPDATE accounts set Balance = Balance - ? where Acc =?";
            String creditQuery="UPDATE accounts set Balance = Balance + ? where Acc =?";
            PreparedStatement debitpreparedStatement=connection.prepareStatement(debitQuery);
            PreparedStatement creditpreparedStatement=connection.prepareStatement(creditQuery);
            Scanner sc=new Scanner(System.in);
            System.out.print("enter the debit account number: ");
            int debit_Acc=sc.nextInt();
            System.out.print("enter the amount to debit: ");
            double amount=sc.nextDouble();
            System.out.print("enter the credit account number: ");
            int credit_Acc=sc.nextInt();

            debitpreparedStatement.setDouble(1,amount);
            debitpreparedStatement.setInt(2,debit_Acc);
            creditpreparedStatement.setDouble(1,amount);
            creditpreparedStatement.setInt(2,credit_Acc);



            if(isSufficient(connection,debit_Acc,amount)){
                debitpreparedStatement.executeUpdate();
                creditpreparedStatement.executeUpdate();
                connection.commit();
                System.out.println("transaction successful");
            }else{
                connection.rollback();
                System.out.println("transaction failed");
            }


        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
