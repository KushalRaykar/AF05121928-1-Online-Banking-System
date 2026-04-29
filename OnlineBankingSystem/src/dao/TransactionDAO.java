package dao;

import java.sql.*;
import util.DBConnection;

public class TransactionDAO {

    public void addTransaction(int userId, String type, double amount) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO transactions(user_id,type,amount) VALUES(?,?,?)");

        ps.setInt(1, userId);
        ps.setString(2, type);
        ps.setDouble(3, amount);

        ps.executeUpdate();
    }

    public void showTransactions(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM transactions WHERE user_id=?");

        ps.setInt(1, userId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(rs.getString("type") + " " +
                               rs.getDouble("amount") + " " +
                               rs.getTimestamp("date"));
        }
    }
}