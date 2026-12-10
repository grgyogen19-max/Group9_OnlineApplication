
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
            System.out.println("Phone Check Error: " + e.getMessage());
        }

        return false;
    }
    
    // CHECK CURRENT AND ALL PREVIOUS PASSWORDS
public boolean isPasswordPreviouslyUsed(
        String email, String phone, String newPassword) {

    String sql;

    if (email != null) {
        sql = "SELECT id, password FROM users WHERE email = ?";
    } else {
        sql = "SELECT id, password FROM users WHERE phone = ?";
    }

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return true;
        }

        int userId;
        String currentPassword;

        // Find the user and current password
        try (PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email != null ? email : phone);

            try (ResultSet rs = pst.executeQuery()) {

                if (!rs.next()) {
                    return false;
                }

                userId = rs.getInt("id");
                currentPassword = rs.getString("password");
            }
        }

        // Check current password
        if (currentPassword.equals(newPassword)) {
            return true;
        }

        // Check ALL previous passwords
        String historySQL =
                "SELECT old_password FROM password_history "
                + "WHERE user_id = ?";

        try (PreparedStatement pst =
                con.prepareStatement(historySQL)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    String oldPassword = rs.getString("old_password");

                    if (oldPassword != null
                            && oldPassword.equals(newPassword)) {
                        return true;
                    }
                }
            }
        }

        // Password is new
        return false;

    } catch (SQLException e) {

        System.out.println("Password Check Error: "
                + e.getMessage());

        // Fail safely if the database check fails
        return true;
    }
}
    // UPDATE PASSWORD AND SAVE THE PREVIOUS PASSWORD
    public boolean updatePassword(
            String email, String phone, String newPassword) {

        String findSQL;

        if (email != null) {
            findSQL = "SELECT id, password FROM users WHERE email = ?";
        } else {
            findSQL = "SELECT id, password FROM users WHERE phone = ?";
        }

        String historySQL =
                "INSERT INTO password_history (user_id, old_password) "
                + "VALUES (?, ?)";

        String updateSQL =
                "UPDATE users SET password = ? WHERE id = ?";

        try (Connection con = DataConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            con.setAutoCommit(false);

            try {
                int userId;
                String oldPassword;

                try (PreparedStatement pst =
                        con.prepareStatement(findSQL)) {

                    pst.setString(1, email != null ? email : phone);

                    try (ResultSet rs = pst.executeQuery()) {

                        if (!rs.next()) {
                            con.rollback();
                            return false;
                        }

                        userId = rs.getInt("id");
                        oldPassword = rs.getString("password");
                    }
                }

                // Save current password in history
                try (PreparedStatement pst =
                        con.prepareStatement(historySQL)) {

                    pst.setInt(1, userId);
                    pst.setString(2, oldPassword);
                    pst.executeUpdate();
                }

                // Update to new password
                try (PreparedStatement pst =
                        con.prepareStatement(updateSQL)) {

                    pst.setString(1, newPassword);
                    pst.setInt(2, userId);

                    if (pst.executeUpdate() == 0) {
                        con.rollback();
                        return false;
                    }
                }

                con.commit();
                return true;

            } catch (SQLException e) {
                con.rollback();
                throw e;
            } finally {
                con.setAutoCommit(true);
            }

        } catch (SQLException e) {
            System.out.println("Password Update Error: "
                    + e.getMessage());
            return false;
        }
    }


}
