
package controller;

import java.util.Properties;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import jakarta.mail.Session;
import jakarta.mail.Message;
import jakarta.mail.Transport;
import jakarta.mail.Authenticator;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.MessagingException;

import jakarta.mail.internet.MimeMessage;
import jakarta.mail.internet.InternetAddress;

public class EmailService {

    // Replace with your sender Gmail address
    private static final String SENDER_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    // Read the App Password from an environment variable
    private static final String APP_PASSWORD =
            System.getenv("NEXACART_GMAIL_APP_PASSWORD");

    public static boolean sendOTP(String recipientEmail, String otp) {

        if (APP_PASSWORD == null || APP_PASSWORD.isEmpty()) {
            System.out.println("Gmail App Password is not configured.");
            return false;
        }

        Properties properties = new Properties();

        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        Session session = Session.getInstance(
                properties,
                new Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(
                                SENDER_EMAIL, APP_PASSWORD);
                    }
                }
        );

        try {
            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(SENDER_EMAIL));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipientEmail)
            );

            message.setSubject("NexaCart - Password Reset OTP");

            message.setText(
                    "Hello,\n\n"
                    + "Your NexaCart password reset OTP is: "
                    + otp + "\n\n"
                    + "This OTP is valid for 5 minutes.\n"
                    + "Do not share this code with anyone.\n\n"
                    + "Thank you,\n"
                    + "NexaCart Team"
            );

            Transport.send(message);

            System.out.println("OTP email sent successfully!");
            return true;

        } catch (MessagingException e) {
            System.out.println("Email sending failed: "
                    + e.getMessage());
            return false;
        }
    }
}
