package jdbcpracticals;

import java.sql.*;

public class ConnectionTest {
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/",
                "root",
                "YOUR_PASSWORD"
            );

            System.out.println("Connected Successfully!");
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
