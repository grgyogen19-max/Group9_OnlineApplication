
package controller;

import dao.UserDAO;
import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Forgetpasswordwithphonenumberfram;
import view.Verifycodeinemailfram;

import javax.swing.JOptionPane;

public class ForgotPasswordEmailController {

    private final ForgotpasswordwithemailFram view;
    private final UserDAO userDAO;

    public ForgotPasswordEmailController(ForgotpasswordwithemailFram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        view.getLoginButton().addActionListener(e -> {
            new LoginFram().setVisible(true);
            view.dispose();
        });

        view.getPhoneNumberButton().addActionListener(e -> {
            new Forgetpasswordwithphonenumberfram().setVisible(true);
            view.dispose();
        });

        view.getEmailButton().addActionListener(e -> {
            view.getEmailAddressField().setEnabled(true);
            view.getEmailButton().setBackground(
                    new java.awt.Color(0, 153, 255));
            view.getPhoneNumberButton().setBackground(
                    new java.awt.Color(240, 240, 240));
        });

        view.getSendCodeButton().addActionListener(e -> sendCode());
    }

    private void sendCode() {

        String email = view.getEmailAddressField().getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please enter your email address!");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$")) {
            JOptionPane.showMessageDialog(view,
                    "Please enter a valid Gmail address!");
            return;
        }

        if (!userDAO.emailExists(email)) {
            JOptionPane.showMessageDialog(view,
                    "This email is not registered!");
            return;
        }

        String otp = PasswordResetSession.generateEmailOTP(email);

        boolean sent = EmailService.sendOTP(email, otp);

        if (sent) {

            JOptionPane.showMessageDialog(view,
                    "A 6-digit verification code has been sent to your email."
                    + "\nPlease check your inbox.");

            new Verifycodeinemailfram().setVisible(true);
            view.dispose();

        } else {

            PasswordResetSession.clear();

            JOptionPane.showMessageDialog(view,
                    "Unable to send the verification code."
                    + "\nPlease check your internet connection and try again.");
        }
    }
}
