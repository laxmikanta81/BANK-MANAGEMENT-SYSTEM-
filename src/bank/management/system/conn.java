package bank.management.system;

import java.sql.*;

public class conn {
    Connection c;
    Statement s;

    public conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/bms", "root", "Papul@a1234");
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}