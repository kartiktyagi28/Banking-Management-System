package BankingManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Accounts {
    private Connection connection;
    private Scanner scanner;
    public Accounts(Connection connection,Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public long open_account(String email)
    {
        if(!account_exist(email))
        {
            throw new RuntimeException("Account Already Exists");
        }
        scanner.nextLine();
        System.out.println("Enter your Full Name : ");
        String full_name = scanner.nextLine();
        System.out.println("Enter Initial amount : ");
        double balance = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter Security Pin : ");
        String security_pin = scanner.nextLine();

        String Query = "INSERT INTO accounts(accounts_number, full_name, email, balance, security_pin) VALUES(?,?,?,?,?)";
        try
        {
            PreparedStatement preparedStatement = connection.prepareStatement(Query);
            long accounts_number = generateAccountNumber();
            preparedStatement.setLong(1, accounts_number);
            preparedStatement.setString(2, full_name);
            preparedStatement.setString(3, email);
            preparedStatement.setDouble(4, balance);
            preparedStatement.setString(5, security_pin);
            int rowAffected = preparedStatement.executeUpdate();
            if(rowAffected > 0)
            {
                return accounts_number;
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        throw new RuntimeException("Failed to create account");
    }


    public long getAccountNumber(String email)
    {
        String query = "SELECT * FROM accounts WHERE email=?";
        try
        {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1,email);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next())
            {
                return resultSet.getLong("accounts_number");
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
        throw new  RuntimeException("Account Number Doesn't Exits!");
    }



    public long generateAccountNumber()
    {
        try
        {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT accounts_number FROM accounts ORDER BY accounts_number Desc LIMIT 1");
            if(resultSet.next()) {
                long lastAccountNumber = resultSet.getLong("accounts_number");
                return lastAccountNumber + 1;
            }
            else
            {
                return 10000100;
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }

        return 10000100;
    }


    public boolean account_exist(String email)
    {
        String query = "SELECT accounts_number FROM accounts WHERE email = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, email);
            ResultSet resultSet = preparedStatement.executeQuery();
            return resultSet.next();
        }
        catch(SQLException e)
        {
            e.printStackTrace();
        }
        return false;
    }

}
