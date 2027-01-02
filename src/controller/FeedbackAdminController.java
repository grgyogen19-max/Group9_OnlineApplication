
package controller;

import dao.FeedbackAdminDAO;
import model.Feedback;
import view.ReportsAdmin;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FeedbackAdminController {

    private final ReportsAdmin view;
    private final FeedbackAdminDAO feedbackDAO;

    public FeedbackAdminController(ReportsAdmin view) {
        this.view = view;
        this.feedbackDAO = new FeedbackAdminDAO();

        loadFeedback();
    }

    public void loadFeedback() {

        DefaultTableModel tableModel =
                (DefaultTableModel) view.getFeedbackTable().getModel();

        tableModel.setRowCount(0);

        List<Feedback> feedbackList =
                feedbackDAO.getAllFeedback();

        int sn = 1;

        for (Feedback feedback : feedbackList) {

            tableModel.addRow(new Object[]{
                sn++,
                feedback.getCustomerName(),
                feedback.getFeedbackType(),
                feedback.getFeedbackText(),
                feedback.getSubmittedAt()
            });
        }
    }
}
