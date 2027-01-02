package controller;

import dao.UserDAO;
import model.EmailService;
import model.PasswordResetSession;

import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Forgetpasswordwithphonenumberfram;
import view.Verifycodeinemailfram;

import javax.swing.JOptionPane;
import java.awt.Color;

public class ForgotPasswordEmailController {

    private final ForgotpasswordwithemailFram view;
    private final UserDAO userDAO;

    public ForgotPasswordEmailController(
            ForgotpasswordwithemailFram view) {

        this.view = view;
        this.userDAO = new UserDAO();
    }

    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    public void openPhoneRecovery() {

        new Forgetpasswordwithphonenumberfram().setVisible(true);
        view.dispose();
    }

    public void selectEmailRecovery() {

        view.getEmailAddressField().setEnabled(true);

        view.getEmailButton().setBackground(
                new Color(0, 153, 255)
        );

        view.getPhoneNumberButton().setBackground(
                new Color(240, 240, 240)
        );
    }

    public void sendCode() {

        String email = view.getEmailAddressField()
                .getText().trim();

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email address!"
            );

            return;
        }

        if (!isValidGmail(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!",
                    "Invalid Email",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        if (!userDAO.emailExists(email)) {

            JOptionPane.showMessageDialog(
                    view,
                    "This email is not registered!",
                    "Email Not Found",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        String otp = PasswordResetSession.generateEmailOTP(email);

        boolean sent = EmailService.sendOTP(email, otp);

        if (sent) {

            JOptionPane.showMessageDialog(
                    view,
                    "A 6-digit verification code has been sent to your email."
                    + "\nPlease check your inbox."
            );

            new Verifycodeinemailfram().setVisible(true);
            view.dispose();

        } else {

            PasswordResetSession.clear();

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to send the verification code."
                    + "\nPlease check your internet connection and try again.",
                    "OTP Sending Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private boolean isValidGmail(String email) {

        return email != null
                && email.matches(
                        "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$"
                );
    }
}