package application;

import java.sql.*;

public class DB {

    private static final String URL =
    		"jdbc:mysql://localhost:3306/week9_LabWork_kalynnacacio?useSSL=false&serverTimezone=UTC";

    private static final String USER = "root";
    private static final String PASS = "Canada@2016";

    static {
        try (Connection c = DriverManager.getConnection(URL, USER, PASS);
             Statement s = c.createStatement()) {
            s.executeUpdate(
                "CREATE TABLE IF NOT EXISTS form (" +
                " id INT AUTO_INCREMENT PRIMARY KEY," +
                " name VARCHAR(50)," +
                " email VARCHAR(50)," +
                " position VARCHAR(50)," +
                " comments VARCHAR(255)," +
                " created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
            );
        } catch (Exception e) {
            System.err.println("Table check failed: " + e.getMessage());
        }
    }

    public static boolean insert(String name, String email, String position, String comments) {
        String sql = "INSERT INTO form (name, email, position, comments) VALUES (?,?,?,?)";
        try (Connection c = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, name);
            p.setString(2, email);
            p.setString(3, position);
            p.setString(4, comments);
            p.executeUpdate();
            System.out.println("Insert OK");
            return true;
        } catch (Exception e) {
            System.err.println("Insert error: " + e.getMessage());
            return false;
        }
    }

    public static String readAll() {
        StringBuilder sb = new StringBuilder();
        String sql = "SELECT id, name, email, position, created_at FROM form ORDER BY id DESC";
        try (Connection c = DriverManager.getConnection(URL, USER, PASS);
             Statement s = c.createStatement();
             ResultSet rs = s.executeQuery(sql)) {
            while (rs.next()) {
                sb.append(String.format("#%d %s | %s | %s | %s%n",
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("position"),
                        rs.getTimestamp("created_at")));
            }
        } catch (Exception e) {
            sb.append("Read error: ").append(e.getMessage());
        }
        if (sb.length() == 0) sb.append("(no records yet)");
        return sb.toString();
    }
}
