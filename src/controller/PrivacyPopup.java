
package controller;

import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class PrivacyPopup {

    public static void showPrivacy(JButton button) {

        String privacyPolicy =
                "NexaCart - Customer Privacy Policy\n\n"
                + "Your Privacy Matters to Us\n\n"
                + "At NexaCart, we respect your privacy and are committed "
                + "to protecting your personal information. We want every "
                + "customer to feel safe and secure while using our online "
                + "shopping application.\n\n"

                + "1. Personal Information\n"
                + "We collect information such as your name, email address "
                + "and phone number to manage your account and provide "
                + "shopping services.\n\n"

                + "2. Information Security\n"
                + "We take appropriate measures to protect your personal "
                + "information from unauthorized access, misuse or disclosure.\n\n"

                + "3. Password Protection\n"
                + "Your account password is private. Never share your "
                + "password or login details with anyone.\n\n"

                + "4. Use of Information\n"
                + "Your information is used to manage your account, process "
                + "orders, provide customer support and improve your shopping "
                + "experience.\n\n"

                + "5. Customer Privacy\n"
                + "We respect your personal information and do not intend "
                + "to disclose it to unauthorized individuals.\n\n"

                + "6. Your Responsibility\n"
                + "Please keep your account information updated and log out "
                + "when using a shared device.\n\n"

                + "Thank You for Choosing NexaCart!\n\n"
                + "Your trust and privacy are important to us. We are "
                + "committed to providing you with a safe and reliable "
                + "shopping experience.\n\n"
                + "NexaCart - Shop Smart, Shop Secure.";

        JTextArea textArea = new JTextArea(privacyPolicy);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setCaretPosition(0);

        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(
                new java.awt.Dimension(450, 400)
        );

        JOptionPane.showMessageDialog(
                button,
                scrollPane,
                "NexaCart - Customer Privacy Policy",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
