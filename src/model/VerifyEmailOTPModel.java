
package model;

public class VerifyEmailOTPModel {

    // VERIFY OTP
    public boolean verifyOTP(String enteredOTP) {

        if (enteredOTP == null
                || !enteredOTP.matches("[0-9]{6}")) {
            return false;
        }

        return PasswordResetSession.verifyOTP(enteredOTP);
    }

    // GET EMAIL
    public String getEmail() {
        return PasswordResetSession.getEmail();
    }

    // RESEND OTP
    public boolean resendOTP() {

        String email = PasswordResetSession.getEmail();

        if (email == null || email.trim().isEmpty()) {
            return false;
        }

        String newOTP =
                PasswordResetSession.generateEmailOTP(email);

        return EmailService.sendOTP(email, newOTP);
    }
}
