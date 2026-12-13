
package controller;

import dao.UserDAO;
import view.Createnewpasswordfram;
import view.LoginFram;

import javax.swing.JOptionPane;

public class CreateNewPasswordController {

    private final Createnewpasswordfram view;
    private final UserDAO userDAO;

    public CreateNewPasswordController(Createnewpasswordfram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        // Reset password button
        view.getResetPasswordButton().addActionListener(e -> resetPassword());

        // Back to login button
        view.getLoginButton().addActionListener(e -> {
            PasswordResetSession.clear();
            new LoginFram().setVisible(true);
            view.dispose();
        });
    }

    private void resetPassword() {

        // Check OTP verification
        if (!PasswordResetSession.isVerified()) {
            JOptionPane.showMessageDialog(view,
                    "Please verify your OTP first!");
            return;
        }

        // Get user information
        String email = PasswordResetSession.getEmail();
        String phone = PasswordResetSession.getPhone();

        if (email == null && phone == null) {
            JOptionPane.showMessageDialog(view,
                    "User information not found!");
            return;
        }

        // Get passwords
        String newPassword = view.getNewPassword();
        String confirmPassword = view.getConfirmPassword();

        // Debugging (does not display actual passwords)
        System.out.println("New password length: " + newPassword.length());
        System.out.println("Confirm password length: " + confirmPassword.length());
        System.out.println("New password empty: " + newPassword.isEmpty());
        System.out.println("Passwords equal: " + newPassword.equals(confirmPassword));

        // Check empty fields
        if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please fill in both password fields!");
            return;
        }

        // Validate password strength
        if (!newPassword.matches(
                "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9]).{8,}$")) {

            JOptionPane.showMessageDialog(view,
                    "Password must contain:\n"
                    + "- At least 8 characters\n"
                    + "- One uppercase letter\n"
                    + "- One lowercase letter\n"
                    + "- At least one number");
            return;
        }

        // Check password confirmation
        if (!newPassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(view,
                    "Passwords do not match!");
            return;
        }

        // Prevent reuse of old passwords
        if (userDAO.isPasswordPreviouslyUsed(
                email, phone, newPassword)) {

            JOptionPane.showMessageDialog(view,
                    "You cannot reuse your current or previous password!");
            return;
        }

        // Update password in MySQL
        boolean updated = userDAO.updatePassword(
                email, phone, newPassword);

        if (updated) {

            PasswordResetSession.clear();

            JOptionPane.showMessageDialog(view,
                    "Password changed successfully!");

            new LoginFram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "Password update failed. Please try again!");
        }
    }
}
