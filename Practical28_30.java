
package jdbcpracticals;

import java.sql.*;
import java.util.Scanner;

public class Practical28_30 {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.print("Enter MySQL Password: ");
            String password = sc.nextLine();

            try (
                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/",
                    "root", password
                );

                Statement stmt = con.createStatement()
            ) {

                System.out.println("Connected Successfully!");

                stmt.executeUpdate(
                    "CREATE DATABASE IF NOT EXISTS studentdb"
                );

                stmt.executeUpdate("USE studentdb");

                stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS Student (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(50), " +
                    "course VARCHAR(50), " +
                    "marks DOUBLE)"
                );

                System.out.println("Student Table Created");

                // Accept Student Details

                System.out.print("Enter Student ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Student Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Course: ");
                String course = sc.nextLine();

                System.out.print("Enter Marks: ");
                double marks = sc.nextDouble();

                // INSERT using Statement

                String sql = "INSERT INTO Student VALUES (" +
                    id + ", '" + name.replace("'", "''") +
                    "', '" + course.replace("'", "''") +
                    "', " + marks + ")";

                int rows = stmt.executeUpdate(sql);

                System.out.println("Rows Inserted: " + rows);

                // SELECT using Statement

                try (ResultSet rs = stmt.executeQuery(
                        "SELECT * FROM Student")) {

                    System.out.println("\nStudent Records:");
                    System.out.println("ID\tName\tCourse\tMarks");

                    while (rs.next()) {

                        System.out.println(
                            rs.getInt("id") + "\t" +
                            rs.getString("name") + "\t" +
                            rs.getString("course") + "\t" +
                            rs.getDouble("marks")
                        );
                    }
                }
            }

            System.out.println("\nResources Closed Successfully");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
