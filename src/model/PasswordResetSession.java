
package model;

import java.security.SecureRandom;

public class PasswordResetSession {

    private static String phone;
    private static String email;
    private static String otp;

    private static long expiryTime;
    private static boolean verified = false;

    private static final SecureRandom random = new SecureRandom();

    private static final long OTP_VALIDITY = 5 * 60 * 1000;

    // GENERATE PHONE OTP
    public static String generatePhoneOTP(String phoneNumber) {
        phone = phoneNumber;
        email = null;
        return generateOTP();
    }

    // GENERATE EMAIL OTP
    public static String generateEmailOTP(String emailAddress) {
        email = emailAddress;
        phone = null;
        return generateOTP();
    }

    // GENERATE SECURE SIX-DIGIT OTP
    private static String generateOTP() {
        otp = String.format("%06d", random.nextInt(1000000));

        expiryTime = System.currentTimeMillis() + OTP_VALIDITY;
        verified = false;

        return otp;
    }

    // VERIFY OTP
    public static boolean verifyOTP(String enteredOTP) {

        if (otp == null || enteredOTP == null) {
            return false;
        }

        if (!enteredOTP.matches("[0-9]{6}")) {
            return false;
        }

        if (System.currentTimeMillis() > expiryTime) {
            clear();
            return false;
        }

        if (otp.equals(enteredOTP)) {
            otp = null;
            verified = true;
            return true;
        }

        return false;
    }

    public static String getPhone() {
        return phone;
    }

    public static String getEmail() {
        return email;
    }

    public static boolean isVerified() {
        return verified;
    }

    // CLEAR SESSION
    public static void clear() {
        phone = null;
        email = null;
        otp = null;
        expiryTime = 0;
        verified = false;
    }
}
