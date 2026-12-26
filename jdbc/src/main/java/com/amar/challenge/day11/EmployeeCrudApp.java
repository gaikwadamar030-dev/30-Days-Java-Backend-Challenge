package com.amar.challenge.day11;
import com.amar.challenge.jdbc.Database;
import java.sql.*;
import java.math.BigDecimal;

public class EmployeeCrudApp {
    public static void main(String[] args) throws SQLException {
        try (Connection c = Database.connect()) {
            int id;
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO employees(name,salary) VALUES (?,?)", Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, "Demo Employee");
                ps.setBigDecimal(2, new BigDecimal("45000.00"));
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Missing generated ID");
                    id = keys.getInt(1);
                }
            }
            System.out.println("CREATE employee ID: " + id);
            try (PreparedStatement ps = c.prepareStatement("SELECT name,salary FROM employees WHERE id=?")) {
                ps.setInt(1,id);
                try (ResultSet rs=ps.executeQuery()) {
                    if (rs.next()) System.out.println("READ: "+rs.getString(1)+" | "+rs.getBigDecimal(2));
                }
            }
            try (PreparedStatement ps=c.prepareStatement("UPDATE employees SET salary=? WHERE id=?")) {
                ps.setBigDecimal(1,new BigDecimal("50000.00")); ps.setInt(2,id);
                System.out.println("UPDATE rows: "+ps.executeUpdate());
            }
            try (PreparedStatement ps=c.prepareStatement("DELETE FROM employees WHERE id=?")) {
                ps.setInt(1,id);
                System.out.println("DELETE rows: "+ps.executeUpdate());
            }
        }
    }
}
