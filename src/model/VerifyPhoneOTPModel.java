
package model;

public class VerifyPhoneOTPModel {

    // GET PHONE NUMBER
    public String getPhone() {
        return PasswordResetSession.getPhone();
    }

    // VERIFY OTP
    public boolean verifyOTP(String enteredOTP) {

        if (enteredOTP == null
                || !enteredOTP.matches("[0-9]{6}")) {
            return false;
        }

        return PasswordResetSession.verifyOTP(enteredOTP);
    }

    // GENERATE NEW PHONE OTP
    public String resendOTP() {

        String phone = PasswordResetSession.getPhone();

        if (phone == null || phone.trim().isEmpty()) {
            return null;
        }

        return PasswordResetSession.generatePhoneOTP(phone);
    }
}
