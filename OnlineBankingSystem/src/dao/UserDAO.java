package dao;

import java.sql.*;
import model.User;
import util.DBConnection;

public class UserDAO {

    public void createUser(User user) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "INSERT INTO users(name,email,password) VALUES(?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, user.getName());
        ps.setString(2, user.getEmail());
        ps.setString(3, user.getPassword());

        ps.executeUpdate();
        System.out.println("Account Created!");
    }

    public User login(String email, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        String sql = "SELECT * FROM users WHERE email=? AND password=?";

        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, email);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            User u = new User();
            u.setId(rs.getInt("id"));
            u.setName(rs.getString("name"));
            u.setEmail(rs.getString("email"));
            u.setBalance(rs.getDouble("balance"));
            return u;
        }
        return null;
    }

    public double getBalance(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT balance FROM users WHERE id=?");
        ps.setInt(1, userId);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getDouble(1);
        return 0;
    }

    public void updateBalance(int userId, double amount) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE users SET balance=? WHERE id=?");
        ps.setDouble(1, amount);
        ps.setInt(2, userId);
        ps.executeUpdate();
    }

    public void deleteUser(int userId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("DELETE FROM users WHERE id=?");
        ps.setInt(1, userId);
        ps.executeUpdate();
    }

    public void updateUser(int userId, String email, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE users SET email=?, password=? WHERE id=?");
        ps.setString(1, email);
        ps.setString(2, password);
        ps.setInt(3, userId);
        ps.executeUpdate();
    }
}