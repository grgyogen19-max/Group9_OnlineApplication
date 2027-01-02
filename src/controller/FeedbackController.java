package controller;

import dao.FeedbackDAO;
import model.FeedbackModel;
import model.User;
import model.UserSession;
import view.FeedbackFrame;
import view.Settingforuser;

import javax.swing.JOptionPane;

public class FeedbackController {

    private final FeedbackFrame view;
    private final FeedbackModel model;
    private final FeedbackDAO feedbackDAO;

    public FeedbackController(FeedbackFrame view) {

        this.view = view;
        this.model = new FeedbackModel();
        this.feedbackDAO = new FeedbackDAO();

        User user = UserSession.getCurrentUser();

        if (user != null) {

            view.setCustomerName(user.getFullName());

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Please log in before submitting feedback."
            );

            view.dispose();
            new view.LoginFram().setVisible(true);
            return;
        }

        view.getSubmitButton().addActionListener(e -> submitFeedback());

        view.getCancelButton().addActionListener(e -> goToSettings());
    }

    private void submitFeedback() {

        model.setCustomerName(view.getCustomerName());
        model.setFeedbackType(view.getFeedbackType());
        model.setFeedbackText(view.getFeedbackText());

        if (!validateFeedback()) {

            JOptionPane.showMessageDialog(
                    view,
                    getValidationError(),
                    "Feedback",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        boolean saved = feedbackDAO.saveFeedback(
                model.getCustomerName().trim(),
                model.getFeedbackType().trim(),
                model.getFeedbackText().trim()
        );

        if (saved) {

            JOptionPane.showMessageDialog(
                    view,
                    "Thank you! Your feedback has been submitted successfully."
            );

            model.clear();
            goToSettings();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to submit feedback. Please try again!",
                    "Feedback",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    private boolean validateFeedback() {

        String name = model.getCustomerName();
        String type = model.getFeedbackType();
        String message = model.getFeedbackText();

        if (name == null || name.trim().isEmpty()
                || type == null || type.trim().isEmpty()
                || message == null || message.trim().isEmpty()) {

            return false;
        }

        if (!name.trim().matches("[a-zA-Z ]+")) {
            return false;
        }

        return type.equalsIgnoreCase("Normal")
                || type.equalsIgnoreCase("Medium")
                || type.equalsIgnoreCase("hard");
    }

    private String getValidationError() {

        String name = model.getCustomerName();
        String type = model.getFeedbackType();
        String message = model.getFeedbackText();

        if (name == null || name.trim().isEmpty()
                || type == null || type.trim().isEmpty()
                || message == null || message.trim().isEmpty()) {

            return "Please fill in all fields!";
        }

        if (!name.trim().matches("[a-zA-Z ]+")) {
            return "Please enter a valid name!";
        }

        return "Please select a valid feedback type!";
    }

    private void goToSettings() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}