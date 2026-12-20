
package controller;

import java.util.Properties;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;

import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

public class EmailService {

    private static final String SENDER_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private static final String APP_PASSWORD =
            System.getenv("NEXACART_GMAIL_APP_PASSWORD");

    // SEND OTP EMAIL
    public static boolean sendOTP(
            String recipientEmail,
            String otp) {

        // CHECK EMAIL
        if (recipientEmail == null
                || recipientEmail.trim().isEmpty()) {

            System.out.println("Recipient email is empty.");
            return false;
        }

        // CHECK OTP
        if (otp == null || !otp.matches("[0-9]{6}")) {

            System.out.println("Invalid OTP.");
            return false;
        }

        // CHECK GMAIL APP PASSWORD
        if (APP_PASSWORD == null || APP_PASSWORD.isEmpty()) {

            System.out.println(
                    "Gmail App Password is not configured."
            );

            return false;
        }

        // SMTP CONFIGURATION
        Properties properties = new Properties();

        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");

        // CREATE EMAIL SESSION
        Session session = Session.getInstance(
                properties,
                new Authenticator() {

                    @Override
                    protected PasswordAuthentication
                            getPasswordAuthentication() {

                        return new PasswordAuthentication(
                                SENDER_EMAIL,
                                APP_PASSWORD
                        );
                    }
                }
        );

        try {

            Message message = new MimeMessage(session);

            message.setFrom(
                    new InternetAddress(SENDER_EMAIL)
            );

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(
                            recipientEmail.trim()
                    )
            );

            message.setSubject(
                    "NexaCart - Password Reset OTP"
            );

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

            System.out.println(
                    "OTP email sent successfully!"
            );

            return true;

        } catch (MessagingException e) {

            System.out.println(
                    "Email sending failed: "
                    + e.getMessage()
            );

            return false;
        }
    }
}
