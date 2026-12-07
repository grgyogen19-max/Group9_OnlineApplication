package controller;

import java.security.SecureRandom;

public class PasswordResetSession {

    private static String email;
    private static String phone;
    private static String otp;
    private static long expiryTime;
    private static boolean verified;

    private static final SecureRandom random = new SecureRandom();

    // EMAIL RECOVERY
    public static String generateOTP(String userEmail) {
        email = userEmail;
        phone = null;
        return createOTP();
    }

    // PHONE RECOVERY
    public static String generatePhoneOTP(
            String userPhone, String userEmail) {

        phone = userPhone;
        email = userEmail;
        return createOTP();
    }

    // GENERATE SIX-DIGIT OTP
    private static String createOTP() {
        otp = String.format("%06d", random.nextInt(1000000));
        expiryTime = System.currentTimeMillis() + (5 * 60 * 1000);
        verified = false;

        return otp;
    }

    // VERIFY OTP
    public static boolean verifyOTP(String enteredOTP) {

        if (otp == null || enteredOTP == null) {
            return false;
        }

        if (System.currentTimeMillis() > expiryTime) {
            clear();
            return false;
        }

        if (otp.equals(enteredOTP)) {
            verified = true;
            otp = null;
            return true;
        }

        return false;
    }

    public static String getEmail() {
        return email;
    }

    public static String getPhone() {
        return phone;
    }

    public static boolean isVerified() {
        return verified;
    }

    public static void clear() {
        email = null;
        phone = null;
        otp = null;
        expiryTime = 0;
        verified = false;
    }
}