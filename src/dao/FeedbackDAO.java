
package dao;

import database.DataConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FeedbackDAO {

    public boolean saveFeedback(String name, String type, String message) {

        String sql = "INSERT INTO feedback "
                + "(customer_name, feedback_type, feedback_text) "
                + "VALUES (?, ?, ?)";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, name);
            pst.setString(2, type);
            pst.setString(3, message);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
