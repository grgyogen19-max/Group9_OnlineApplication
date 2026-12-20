
package controller;

import java.security.SecureRandom;

public class PasswordResetSession {

    private static String phone;
    private static String email;
    private static String otp;

    private static long expiryTime;
    private static boolean verified = false;

    private static final SecureRandom random =
            new SecureRandom();

    // Generate OTP for phone number
    public static String generatePhoneOTP(String phoneNumber) {

        phone = phoneNumber;
        email = null;

        return generateOTP();
    }

    // Generate OTP for email
    public static String generateEmailOTP(String emailAddress) {

        email = emailAddress;
        phone = null;

        return generateOTP();
    }

    // Generate secure six-digit OTP
    private static String generateOTP() {

        otp = String.format("%06d",
                random.nextInt(1000000));

        expiryTime = System.currentTimeMillis()
                + (5 * 60 * 1000);

        verified = false;

        return otp;
    }

    // Verify OTP
    public static boolean verifyOTP(String enteredOTP) {

        if (otp == null || enteredOTP == null) {
            return false;
        }

        // Check expiration
        if (System.currentTimeMillis() > expiryTime) {

            otp = null;
            verified = false;

            return false;
        }

        // Check OTP
        if (otp.equals(enteredOTP)) {

            // OTP can only be used once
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

    // Clear password reset session
    public static void clear() {

        phone = null;
        email = null;
        otp = null;

        expiryTime = 0;

        verified = false;
    }
}
