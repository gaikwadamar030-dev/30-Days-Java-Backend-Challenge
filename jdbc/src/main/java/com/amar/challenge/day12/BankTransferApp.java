package com.amar.challenge.day12;
import com.amar.challenge.jdbc.Database;
import java.sql.*;
import java.math.BigDecimal;

public class BankTransferApp {
    // Educational transfer simulation; not a real banking system.
    public static void transfer(int from, int to, BigDecimal amount) throws SQLException {
        if (from == to || amount.signum() <= 0 || amount.scale() > 2)
            throw new IllegalArgumentException("Choose distinct accounts and a positive amount (max 2 decimals)");
        try (Connection c = Database.connect()) {
            c.setAutoCommit(false);
            try {
                try (PreparedStatement debit = c.prepareStatement(
                        "UPDATE accounts SET balance=balance-? WHERE id=? AND balance>=?")) {
                    debit.setBigDecimal(1,amount); debit.setInt(2,from); debit.setBigDecimal(3,amount);
                    if (debit.executeUpdate()!=1) throw new SQLException("Insufficient balance or invalid account");
                }
                try (PreparedStatement credit = c.prepareStatement("UPDATE accounts SET balance=balance+? WHERE id=?")) {
                    credit.setBigDecimal(1,amount); credit.setInt(2,to);
                    if (credit.executeUpdate()!=1) throw new SQLException("Destination account not found");
                }
                c.commit();
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
    public static void main(String[] args) throws SQLException {
        transfer(1,2,new BigDecimal("100.00"));
        System.out.println("Transfer committed.");
        try {
            transfer(1,999,new BigDecimal("10.00"));
        } catch (SQLException e) {
            System.out.println("Transfer rolled back: " + e.getMessage());
        }
        try (Connection c=Database.connect(); Statement s=c.createStatement();
             ResultSet r=s.executeQuery("SELECT id,name,balance FROM accounts ORDER BY id")) {
            while(r.next()) System.out.println(r.getInt(1)+" | "+r.getString(2)+" | "+r.getBigDecimal(3));
        }
    }
}
