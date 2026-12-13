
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
            System.out.println("Register Error: " + e.getMessage());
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

        String sql = "SELECT email FROM users WHERE email = ?";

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
            System.out.println("Email Check Error: " + e.getMessage());
            return false;
        }
    }

    // CHECK PHONE
    public boolean phoneExists(String phone) {

        String sql = "SELECT phone FROM users WHERE phone = ?";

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
            return false;
        }
    }

// CHECK PREVIOUS PASSWORD
public boolean isPasswordPreviouslyUsed(
        String email,
        String phone,
        String newPassword) {

    String currentSql =
            "SELECT password FROM users "
            + "WHERE (email = ? OR phone = ?) "
            + "AND password = ?";

    String historySql =
            "SELECT ph.old_password "
            + "FROM password_history ph "
            + "JOIN users u ON ph.user_id = u.id "
            + "WHERE (u.email = ? OR u.phone = ?) "
            + "AND ph.old_password = ?";

    try (Connection con = DataConnection.getConnection()) {

        if (con == null) {
            return false;
        }

        // Check current password
        try (PreparedStatement pst = con.prepareStatement(currentSql)) {

            pst.setString(1, email);
            pst.setString(2, phone);
            pst.setString(3, newPassword);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return true;
                }
            }
        }

        // Check password history
        try (PreparedStatement pst = con.prepareStatement(historySql)) {

            pst.setString(1, email);
            pst.setString(2, phone);
            pst.setString(3, newPassword);

            try (ResultSet rs = pst.executeQuery()) {
                return rs.next();
            }
        }

    } catch (SQLException e) {
        System.out.println("Password History Error: " + e.getMessage());
    }

    return false;
}

   // UPDATE PASSWORD
public boolean updatePassword(
        String email,
        String phone,
        String newPassword) {

    String historySql =
            "INSERT INTO password_history (user_id, old_password) "
            + "SELECT id, password FROM users "
            + "WHERE (email = ? OR phone = ?)";

    String updateSql =
            "UPDATE users SET password = ? "
            + "WHERE (email = ? OR phone = ?)";

    Connection con = null;

    try {
        con = DataConnection.getConnection();

        if (con == null) {
            return false;
        }

        con.setAutoCommit(false);

        // Save old password
        try (PreparedStatement pst = con.prepareStatement(historySql)) {

            pst.setString(1, email);
            pst.setString(2, phone);

            pst.executeUpdate();
        }

        // Update new password
        try (PreparedStatement pst = con.prepareStatement(updateSql)) {

            pst.setString(1, newPassword);
            pst.setString(2, email);
            pst.setString(3, phone);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
                return false;
            }
        }

    } catch (SQLException e) {

        System.out.println("Update Password Error: " + e.getMessage());

        if (con != null) {
            try {
                con.rollback();
            } catch (SQLException rollbackError) {
                System.out.println(rollbackError.getMessage());
            }
        }

        return false;

    } finally {

        if (con != null) {
            try {
                con.setAutoCommit(true);
                con.close();
            } catch (SQLException e) {
                System.out.println(
                        "Database Close Error: " + e.getMessage());
            }
        }
    }
}
}
