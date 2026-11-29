

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankAccountDAO {

    public void insertAccount(BankAccount account, String accountType) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO bank_accounts VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, account.getAccountId());
            ps.setString(2, account.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, account.getBalance());

            ps.executeUpdate();

            System.out.println("Account created successfully!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchAccount(int accountId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM bank_accounts WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\nAccount Details");

                System.out.println("Account ID: " + rs.getInt("accountId"));
                System.out.println("Customer Name: " + rs.getString("customerName"));
                System.out.println("Account Type: " + rs.getString("accountType"));
                System.out.println("Balance: " + rs.getDouble("balance"));

            } else {
                System.out.println("Account not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deposit(int accountId, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bank_accounts SET balance = balance + ? WHERE accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount deposited successfully!");
            } else {
                System.out.println("Account not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void withdraw(int accountId, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "UPDATE bank_accounts SET balance = balance - ? WHERE accountId = ? AND balance >= ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Amount withdrawn successfully!");
            } else {
                System.out.println("Insufficient balance or account not found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}