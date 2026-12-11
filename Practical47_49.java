
package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical47_49 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter MySQL Password: ");
        String password = sc.nextLine();

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/", "root", password);
             Statement stmt = con.createStatement()) {

            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS bankdb");
            stmt.executeUpdate("USE bankdb");

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Account (" +
                "id INT PRIMARY KEY, balance DOUBLE)"
            );

            stmt.executeUpdate(
                "INSERT IGNORE INTO Account VALUES (1,5000),(2,3000)"
            );

            System.out.print("Enter Amount to Transfer: ");
            double amount = sc.nextDouble();

            con.setAutoCommit(false);

            try {
                if (!Double.isFinite(amount) || amount <= 0) {
                    throw new SQLException("Invalid amount", "45000");
                }

                int debit = stmt.executeUpdate(
                    "UPDATE Account SET balance = balance - " + amount +
                    " WHERE id = 1 AND balance >= " + amount
                );

                if (debit != 1) {
                    throw new SQLException("Insufficient Balance", "45000");
                }

                int credit = stmt.executeUpdate(
                    "UPDATE Account SET balance = balance + " + amount +
                    " WHERE id = 2"
                );

                if (credit != 1) {
                    throw new SQLException("Receiver Not Found", "45000");
                }

                con.commit();

                System.out.println("Transaction Successful!");
                System.out.println("Changes Committed!");

            } catch (SQLException e) {

                con.rollback();

                System.out.println("Transaction Failed!");
                System.out.println("Changes Rolled Back!");
                System.out.println("SQL State: " + e.getSQLState());
                System.out.println("Error Code: " + e.getErrorCode());
                System.out.println("Message: " + e.getMessage());

            } finally {
                con.setAutoCommit(true);
            }

            try (ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM Account ORDER BY id")) {

                System.out.println("\nAccount Balances:");

                while (rs.next()) {
                    System.out.println("Account " + rs.getInt("id")
                            + ": " + rs.getDouble("balance"));
                }
            }

        } catch (SQLException e) {

            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("Error Code: " + e.getErrorCode());
            System.out.println("Message: " + e.getMessage());
        }

        sc.close();
    }
}
