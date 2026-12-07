
package dao;

import database.DataConnection;
import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    // REGISTER USER
    public boolean registerUser(User user) {

        String sql = "INSERT INTO users "
                + "(full_name, email, phone, password) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, user.getFullName());
                pst.setString(2, user.getEmail());
                pst.setString(3, user.getPhone());
                pst.setString(4, user.getPassword());

                return pst.executeUpdate() > 0;
            }

        } catch (SQLException e) {

            System.out.println("Registration Error: " + e.getMessage());
            return false;
        }
    }

    // LOGIN USER
    public User loginUser(String email, String password) {

        String sql = "SELECT * FROM users "
                + "WHERE email = ? AND password = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, email);
                pst.setString(2, password);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {

                        User user = new User();

                        user.setId(rs.getInt("id"));
                        user.setFullName(rs.getString("full_name"));
                        user.setEmail(rs.getString("email"));
                        user.setPhone(rs.getString("phone"));
                        user.setPassword(rs.getString("password"));

                        return user;
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println("Login Error: " + e.getMessage());
        }

        return null;
    }

    // CHECK EMAIL
    public boolean emailExists(String email) {

        String sql = "SELECT id FROM users WHERE email = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, email);

                try (ResultSet rs = pst.executeQuery()) {
                    return rs.next();
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    // UPDATE PASSWORD
    public boolean updatePassword(String email, String newPassword) {

        String sql = "UPDATE users SET password = ? WHERE email = ?";

        try (Connection con = DataConnection.getConnection()) {

           if (con == null) {
              return false;
           }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

               pst.setString(1, newPassword);
               pst.setString(2, email);

               return pst.executeUpdate() > 0;
           }

        } catch (SQLException e) {
           e.printStackTrace();
           return false;
       }
    
    }
    // CHECK PHONE NUMBER
public boolean phoneExists(String phone) {

    String sql = "SELECT id FROM users WHERE phone = ?";

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, phone);

            try (ResultSet rs = pst.executeQuery()) {
                return rs.next();
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
   }
   // GET EMAIL USING PHONE NUMBER
public String getEmailByPhone(String phone) {

    String sql = "SELECT email FROM users WHERE phone = ?";

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return null;
        }

        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, phone);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("email");
                }
            }
        }

        } catch (SQLException e) {
            e.printStackTrace();
        }

          return null;
      }
    
}

