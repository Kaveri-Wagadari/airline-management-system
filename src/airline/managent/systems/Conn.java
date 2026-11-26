package airline.managent.systems;

import java.sql.*;

public class Conn {
    
    Connection c;
    Statement s;
    
    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Load JDBC Driver
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/airlinemanagementsystems", "root", "ShivKavya2026"); // Corrected URL
            s = c.createStatement();
            System.out.println("Database Connected Successfully!"); // Debugging message
        } catch (Exception e) {
            e.printStackTrace();
        }
    }  

    // ✅ Move main method outside constructor
    public static void main(String[] args) {
        new Conn(); // Test database connection
    }
}
