package controller;

import dao.UserDAO;
import model.ChangePasswordModel;
import model.User;
import model.UserSession;
import view.SecurityForUser_S;
import view.Settingforuser;

import javax.swing.JOptionPane;

public class SecurityController {

    private final SecurityForUser_S view;
    private final ChangePasswordModel model;
    private final UserDAO userDAO;

    public SecurityController(SecurityForUser_S view) {

        this.view = view;
        this.model = new ChangePasswordModel();
        this.userDAO = new UserDAO();

        this.view.getSubmitButton()
                .addActionListener(e -> changePassword());

        this.view.getCancelButton()
                .addActionListener(e -> clearFields());

        this.view.getBackButton()
                .addActionListener(e -> goBack());
    }

    private void changePassword() {

        model.setCurrentPassword(
                new String(view.getCurrentPasswordField().getPassword()));

        model.setNewPassword(
                new String(view.getNewPasswordField().getPassword()));

        if (!validatePasswordChange()) {

            JOptionPane.showMessageDialog(
                    view,
                    model.getErrorMessage(),
                    "Security Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        User user = UserSession.getCurrentUser();

        boolean updated = userDAO.updatePassword(
                user.getEmail(),
                user.getPhone(),
                model.getNewPassword()
        );

        if (!updated) {

            JOptionPane.showMessageDialog(
                    view,
                    "Password update failed. Please try again!",
                    "Security Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        user.setPassword(model.getNewPassword());
        UserSession.setCurrentUser(user);

        JOptionPane.showMessageDialog(
                view,
                "Your password has been changed successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

        clearFields();
    }

    private boolean validatePasswordChange() {

        model.setErrorMessage(null);

        User user = UserSession.getCurrentUser();

        if (user == null) {
            model.setErrorMessage("Please log in first!");
            return false;
        }

        String currentPassword = model.getCurrentPassword();
        String newPassword = model.getNewPassword();

        if (currentPassword == null || currentPassword.isEmpty()
                || newPassword == null || newPassword.isEmpty()) {

            model.setErrorMessage(
                    "Please fill in all password fields!");

            return false;
        }

        if (!userDAO.verifyCurrentPassword(
                user.getId(),
                currentPassword)) {

            model.setErrorMessage(
                    "Current password is incorrect!");

            return false;
        }

        if (newPassword.length() < 8 || newPassword.length() > 30) {

            model.setErrorMessage(
                    "Password must be between 8 and 30 characters!");

            return false;
        }

        if (!newPassword.matches(".*[A-Z].*")
                || !newPassword.matches(".*[a-z].*")) {

            model.setErrorMessage(
                    "Password must contain uppercase and lowercase letters!");

            return false;
        }

        if (!newPassword.matches(".*[0-9].*")) {

            model.setErrorMessage(
                    "Password must contain at least one number!");

            return false;
        }

        if (!newPassword.matches(".*[^a-zA-Z0-9].*")) {

            model.setErrorMessage(
                    "Password must contain at least one special character!");

            return false;
        }

        if (userDAO.isPasswordPreviouslyUsed(
                user.getEmail(),
                user.getPhone(),
                newPassword)) {

            model.setErrorMessage(
                    "You cannot reuse an old password!");

            return false;
        }

        return true;
    }

    private void clearFields() {

        view.getCurrentPasswordField().setText("");
        view.getNewPasswordField().setText("");

        model.clear();
    }

    private void goBack() {

        new Settingforuser().setVisible(true);
        view.dispose();
    }
}