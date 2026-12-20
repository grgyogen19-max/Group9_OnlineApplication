
package controller;

import dao.UserDAO;
import view.Forgetpasswordwithphonenumberfram;
import view.ForgotpasswordwithemailFram;
import view.LoginFram;
import view.Verifycodewithphonenumberfram;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import javax.swing.JOptionPane;

public class ForgotPasswordPhoneController {

    private final Forgetpasswordwithphonenumberfram view;
    private final UserDAO userDAO;

    public ForgotPasswordPhoneController(
            Forgetpasswordwithphonenumberfram view) {

        this.view = view;
        setupPhoneNumberValidation();
        this.userDAO = new UserDAO();

        // Login button
        view.getLoginButton().addActionListener(e -> {
            new LoginFram().setVisible(true);
            view.dispose();
        });

        // Email button
        view.getEmailButton().addActionListener(e -> {
            new ForgotpasswordwithemailFram().setVisible(true);
            view.dispose();
        });

        // Phone number button
        view.getPhoneNumberButton().addActionListener(e -> {
    view.getPhoneNumberField().setEditable(true);
    view.getPhoneNumberField().setText("+977 ");
    view.getPhoneNumberField().setCaretPosition(5);
    view.getPhoneNumberField().requestFocusInWindow();
});

        // Send code button
        view.getSendCodeButton().addActionListener(e -> sendCode());
    }
private void setupPhoneNumberValidation() {

    javax.swing.JTextField field = view.getPhoneNumberField();

    ((javax.swing.text.AbstractDocument) field.getDocument())
            .setDocumentFilter(new javax.swing.text.DocumentFilter() {

        private final String PREFIX = "+977 ";

        @Override
        public void replace(FilterBypass fb, int offset, int length,
                String text, javax.swing.text.AttributeSet attr)
                throws javax.swing.text.BadLocationException {

            String current = fb.getDocument().getText(
                    0, fb.getDocument().getLength());

            String newText = new StringBuilder(current)
                    .replace(offset, offset + length,
                            text == null ? "" : text)
                    .toString();

            if (!newText.startsWith(PREFIX)) {
                return;
            }

            String digits = newText.substring(PREFIX.length());

            if (digits.matches("[0-9]{0,10}")) {
                fb.replace(0, fb.getDocument().getLength(),
                        newText, attr);
            }
        }

        @Override
        public void insertString(FilterBypass fb, int offset,
                String text, javax.swing.text.AttributeSet attr)
                throws javax.swing.text.BadLocationException {

            replace(fb, offset, 0, text, attr);
        }

        @Override
        public void remove(FilterBypass fb, int offset, int length)
                throws javax.swing.text.BadLocationException {

            if (offset < PREFIX.length()) {
                return;
            }

            fb.remove(offset, length);
        }
    });

    field.setText("+977 ");
    field.setCaretPosition(5);
}
    private void sendCode() {

        String phone = view.getPhoneNumberField().getText()
                .replace("+977", "")
                .replaceAll("[^0-9]", "")
                .trim();

        if (!phone.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(view,
                    "Please enter a valid 10-digit Nepal phone number!");
            return;
        }

        if (!userDAO.phoneExists(phone)) {
            JOptionPane.showMessageDialog(view,
                    "This phone number is not registered!");
            return;
        }

        String otp = PasswordResetSession.generatePhoneOTP(phone);

        JOptionPane.showMessageDialog(view,
                "Your demo OTP is: " + otp
                + "\nThis code expires in 5 minutes.");

        new Verifycodewithphonenumberfram().setVisible(true);
        view.dispose();
    }
}
