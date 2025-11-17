package test;

import database.DataBaseConnection;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class testDataBase {
    public static void main(String[] args) {
        try (Connection con = DataBaseConnection.getConnection()) {
            if (con != null) {
                System.out.println("✅ Database connected successfully!");

                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT username, role FROM users");
                System.out.println("---- Users in DB ----");
                while (rs.next()) {
                    System.out.println(rs.getString("username") + " | " + rs.getString("role"));
                }
                rs.close();
                stmt.close();
            } else {
                System.out.println("❌ Failed to connect to database.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
