package BankingManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountManager {
    private Connection connection;
    private Scanner scanner;
    public AccountManager(Connection connection,Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void transfer_money(long sender_account_number) throws SQLException
    {
        scanner.nextLine();
        System.out.println("Enter Receiver Account Number : ");
        long receiver_account_number = scanner.nextLong();
        System.out.println("Enter amount : ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter your security pin : ");
        String security_pin = scanner.nextLine();

        try
        {
            connection.setAutoCommit(false);
            if(receiver_account_number != 0 && sender_account_number != 0 && receiver_account_number != sender_account_number)
            {
                String query = "SELECT balance FROM accounts WHERE accounts_number=? AND security_pin=?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setLong(1, sender_account_number);
                preparedStatement.setString(2, security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();
                if(resultSet.next())
                {
                    double current_balance = resultSet.getDouble("balance");
                    if(amount < current_balance)
                    {
                        String debit_query = "UPDATE accounts SET balance = balance - ? WHERE accounts_number=?";
                        String credit_query = "UPDATE accounts SET balance = balance + ? WHERE accounts_number=?";

                        // Debit and Credit prepared statements
                        PreparedStatement debitPreparedStatement = connection.prepareStatement(debit_query);
                        PreparedStatement creditPreparedStatement = connection.prepareStatement(credit_query);

                        //Set Values for debit and credit prepared statements
                        debitPreparedStatement.setDouble(1, amount);
                        debitPreparedStatement.setLong(2, sender_account_number);
                        creditPreparedStatement.setDouble(1, amount);
                        creditPreparedStatement.setLong(2, receiver_account_number);
                        int rowAffected1 = debitPreparedStatement.executeUpdate();
                        int rowAffected2 = creditPreparedStatement.executeUpdate();
                        if(rowAffected1 > 0 && rowAffected2 > 0)
                        {
                            System.out.println("Transaction Successful!");
                            System.out.println("Rs."+amount+" transfer successfully!");
                            connection.commit();
                            connection.setAutoCommit(true);
                            return;
                        }
                        else
                        {
                            System.out.println("Transaction Failed!");
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                    }
                    else
                    {
                        System.out.println("Insufficient Balance!");
                    }
                }
                else {
                    System.out.println("Invalid Security pin!!");
                }
            }
            else {
                System.out.println("Account number is invalid!!");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        connection.setAutoCommit(true);
    }


    public void credit_money(long accounts_number) throws SQLException
    {
        scanner.nextLine();
        System.out.println("Enter amount : ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security Pin : ");
        String security_pin = scanner.nextLine();
        try
        {
            connection.setAutoCommit(false);
            if(accounts_number != 0) {
                String query = "SELECT * FROM accounts WHERE accounts_number =? AND security_pin=?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setLong(1, accounts_number);
                preparedStatement.setString(2, security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE accounts_number=?";
                    PreparedStatement preparedStatement2 = connection.prepareStatement(creditQuery);
                    preparedStatement2.setDouble(1, amount);
                    preparedStatement2.setLong(2, accounts_number);
                    int rowAffected = preparedStatement2.executeUpdate();
                    if (rowAffected > 0) {
                        System.out.println("Rs." + amount + " credited Successfully!");
                        connection.commit();
                        connection.setAutoCommit(true);
                        return;
                    } else {
                        System.out.println("Transaction Failed!!");
                        connection.rollback();
                        connection.setAutoCommit(true);
                    }
                } else {
                    System.out.println("Invalid Pin!");
                }
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        connection.setAutoCommit(true);
    }

    public void debit_money(long accounts_number) throws SQLException
    {
        scanner.nextLine();
        System.out.println("Enter amount : ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security Pin : ");
        String security_pin = scanner.nextLine();
        try
        {
            connection.setAutoCommit(false);
            if(accounts_number != 0) {
                String query = "SELECT * FROM accounts WHERE accounts_number =? AND security_pin=?";
                PreparedStatement preparedStatement = connection.prepareStatement(query);
                preparedStatement.setLong(1, accounts_number);
                preparedStatement.setString(2, security_pin);
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    double current_balance = resultSet.getDouble("balance");
                    if (current_balance > amount) {
                        String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE accounts_number=?";
                        PreparedStatement preparedStatement2 = connection.prepareStatement(debitQuery);
                        preparedStatement2.setDouble(1, amount);
                        preparedStatement2.setLong(2, accounts_number);
                        int rowAffected = preparedStatement2.executeUpdate();
                        if (rowAffected > 0) {
                            System.out.println("Rs." + amount + " debited Successfully!");
                            connection.commit();
                            connection.setAutoCommit(true);
                            return;
                        } else {
                            System.out.println("Transaction Failed!!");
                            connection.rollback();
                            connection.setAutoCommit(true);
                        }
                    } else {
                        System.out.println("Insufficient Balance!");
                    }
                }
                else
                {
                    System.out.println("Invalid Pin!");
                }
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        connection.setAutoCommit(true);
    }

    public void check_balance(long accounts_number)
    {
        scanner.nextLine();
        System.out.println("Enter pin : ");
        String security_pin = scanner.nextLine();
        String query = "SELECT balance FROM accounts WHERE accounts_number=? AND security_pin=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setLong(1, accounts_number);
            preparedStatement.setString(2, security_pin);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                double balance = resultSet.getDouble("balance");
                System.out.println("Balance : "+ balance);
            }
            else
            {
                System.out.println("Invalid Pin!");
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
    }
}
