// JDBC connection setup
//this is database connection code
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234"; 

    
    public static Connection getConnection() {
        try {
           
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            return con;

        } catch (Exception e) {
            System.out.println("Connection failed!");
            e.printStackTrace(); 
            return null;
        }
    }

   
    public static void initializeDatabase() {
        try (Connection con = getConnection();
             Statement st = con.createStatement()) {

            String query = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY, " +
                    "name VARCHAR(100), " +
                    "age INT, " +
                    "course VARCHAR(100))";

            st.executeUpdate(query);

            System.out.println("Table checked/created successfully!");

        } catch (Exception e) {
            System.out.println("Error initializing database: " + e.getMessage());
        }
    }
}