package controller;

import dao.UserDAO;
import model.ForgotPasswordModel;
import model.PasswordResetSession;

import view.Createnewpasswordfram;
import view.LoginFram;

import javax.swing.JOptionPane;

public class CreateNewPasswordController {

    private final Createnewpasswordfram view;
    private final UserDAO userDAO;

    public CreateNewPasswordController(
            Createnewpasswordfram view) {

        this.view = view;
        this.userDAO = new UserDAO();
    }

    public void resetPassword() {

        if (!PasswordResetSession.isVerified()) {

            showError("Please verify your OTP first!");
            return;
        }

        String email = PasswordResetSession.getEmail();
        String phone = PasswordResetSession.getPhone();

        if ((email == null || email.isEmpty())
                && (phone == null || phone.isEmpty())) {

            showError("User information not found!");
            return;
        }

        ForgotPasswordModel passwordModel =
                new ForgotPasswordModel(
                        email,
                        phone,
                        view.getNewPassword(),
                        view.getConfirmPassword()
                );

        String newPassword = passwordModel.getNewPassword();
        String confirmPassword =
                passwordModel.getConfirmPassword();

        if (!arePasswordsFilled(
                newPassword,
                confirmPassword)) {

            showError("Please fill in both password fields!");
            return;
        }

        if (!isValidPassword(newPassword)) {

            showError(
                    "Password must contain:\n"
                    + "- At least 8 characters\n"
                    + "- One uppercase letter\n"
                    + "- One lowercase letter\n"
                    + "- At least one number"
            );

            return;
        }

        if (!passwordsMatch(
                newPassword,
                confirmPassword)) {

            showError("Passwords do not match!");
            return;
        }

        if (userDAO.isPasswordPreviouslyUsed(
                email,
                phone,
                newPassword)) {

            showError(
                    "You cannot reuse your current or previous password!"
            );

            return;
        }

        boolean updated = userDAO.updatePassword(
                email,
                phone,
                newPassword
        );

        if (updated) {

            PasswordResetSession.clear();

            JOptionPane.showMessageDialog(
                    view,
                    "Password changed successfully!"
            );

            new LoginFram().setVisible(true);

            view.dispose();

        } else {

            showError(
                    "Password update failed. Please try again!"
            );
        }
    }

    public void openLogin() {

        PasswordResetSession.clear();

        new LoginFram().setVisible(true);

        view.dispose();
    }

    private boolean isValidPassword(String password) {

        return password != null
                && password.matches(
                        "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}$"
                );
    }

    private boolean arePasswordsFilled(
            String password,
            String confirmPassword) {

        return password != null
                && confirmPassword != null
                && !password.isEmpty()
                && !confirmPassword.isEmpty();
    }

    private boolean passwordsMatch(
            String password,
            String confirmPassword) {

        return password != null
                && password.equals(confirmPassword);
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                view,
                message,
                "Password Reset",
                JOptionPane.ERROR_MESSAGE
        );
    }
}