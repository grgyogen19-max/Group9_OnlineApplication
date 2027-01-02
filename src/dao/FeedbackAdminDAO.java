
package dao;

import database.DataConnection;
import model.Feedback;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class FeedbackAdminDAO {

    public List<Feedback> getAllFeedback() {

        List<Feedback> feedbackList = new ArrayList<>();

        String sql = "SELECT id, customer_name, feedback_type, "
                + "feedback_text, submitted_at "
                + "FROM feedback ORDER BY submitted_at DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Feedback feedback = new Feedback();

                feedback.setId(rs.getInt("id"));
                feedback.setCustomerName(
                        rs.getString("customer_name"));
                feedback.setFeedbackType(
                        rs.getString("feedback_type"));
                feedback.setFeedbackText(
                        rs.getString("feedback_text"));
                feedback.setSubmittedAt(
                        rs.getTimestamp("submitted_at"));

                feedbackList.add(feedback);
            }

        } catch (Exception e) {
            System.out.println(
                    "Error loading feedback: " + e.getMessage());
        }

        return feedbackList;
    }
}
