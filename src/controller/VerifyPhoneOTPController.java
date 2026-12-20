
package controller;

import view.Verifycodewithphonenumberfram;
import view.Createnewpasswordfram;
import view.Forgetpasswordwithphonenumberfram;
import view.LoginFram;

import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class VerifyPhoneOTPController {

    private final Verifycodewithphonenumberfram view;

    public VerifyPhoneOTPController(Verifycodewithphonenumberfram view) {

        this.view = view;

        // Setup OTP input fields
        setupOTPFields();

        // Display phone number
        String phone = PasswordResetSession.getPhone();

        if (phone != null) {
            view.setPhoneMessage(phone);
        }

        // Verify OTP
        view.getVerifyCodeButton().addActionListener(e -> verifyCode());

        // Resend OTP
        view.getResendCodeButton().addActionListener(e -> resendCode());

        // Change phone number
        view.getChangePhoneButton().addActionListener(e -> {
            new Forgetpasswordwithphonenumberfram().setVisible(true);
            view.dispose();
        });

        // Back to login
        view.getLoginButton().addActionListener(e -> {
            PasswordResetSession.clear();
            new LoginFram().setVisible(true);
            view.dispose();
        });
    }

    // OTP field validation and navigation
    private void setupOTPFields() {

        JTextField[] fields = view.getOTPFields();

        for (int i = 0; i < fields.length; i++) {

            final int index = i;
            JTextField field = fields[i];

            // Allow only one digit in each box
            ((AbstractDocument) field.getDocument())
                    .setDocumentFilter(new DocumentFilter() {

                @Override
                public void insertString(FilterBypass fb, int offset,
                        String text, AttributeSet attr)
                        throws BadLocationException {

                    if (text != null && text.matches("[0-9]")
                            && fb.getDocument().getLength() == 0) {

                        fb.insertString(offset, text, attr);
                    }
                }

                @Override
                public void replace(FilterBypass fb, int offset,
                        int length, String text, AttributeSet attr)
                        throws BadLocationException {

                    if (text == null || text.isEmpty()) {
                        fb.replace(offset, length, text, attr);
                        return;
                    }

                    if (text.matches("[0-9]")
                            && (fb.getDocument().getLength() - length) == 0) {

                        fb.replace(offset, length, text, attr);
                    }
                }
            });

            // Select digit when clicking a box
            field.addFocusListener(new FocusAdapter() {
                @Override
                public void focusGained(FocusEvent e) {
                    field.selectAll();
                }
            });

            field.addKeyListener(new KeyAdapter() {

                @Override
                public void keyReleased(KeyEvent e) {

                    if (field.getText().length() == 1
                            && index < fields.length - 1) {

                        fields[index + 1].requestFocusInWindow();
                    }
                }

                @Override
                public void keyPressed(KeyEvent e) {

                    if (e.getKeyCode() == KeyEvent.VK_BACK_SPACE
                            && field.getText().isEmpty()
                            && index > 0) {

                        fields[index - 1].requestFocusInWindow();
                    }
                }
            });
        }

        fields[0].requestFocusInWindow();
    }

    // Verify OTP
    private void verifyCode() {

        String enteredOTP = view.getEnteredOTP();

        if (!enteredOTP.matches("[0-9]{6}")) {
            JOptionPane.showMessageDialog(view,
                    "Please enter all 6 digits!");
            return;
        }

        if (PasswordResetSession.verifyOTP(enteredOTP)) {

            JOptionPane.showMessageDialog(view,
                    "Phone OTP verified successfully!");

            new Createnewpasswordfram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "Invalid or expired OTP. Please try again.");
        }
    }

    // Resend demo OTP
    private void resendCode() {

        String phone = PasswordResetSession.getPhone();

        if (phone == null) {
            JOptionPane.showMessageDialog(view,
                    "Please enter your phone number again.");
            return;
        }

        String otp = PasswordResetSession.generatePhoneOTP(phone);

        view.clearOTPFields();

        JOptionPane.showMessageDialog(view,
                "Your new demo OTP is: " + otp
                + "\nThis code expires in 5 minutes.");
    }
}
