
package controller;

import dao.UserDAO;
import model.User;
import view.SingnUpFram;
import view.LoginFram;
import view.ContinuewithGooglefram;

import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class SignUpController {

    private final SingnUpFram view;
    private final UserDAO userDAO = new UserDAO();
    private boolean termsAccepted = false;

    public SignUpController(SingnUpFram view) {

        this.view = view;
      

        // Set phone number prefix
        view.getPhoneNumberField().setText("+977 ");
        setPhoneNumberValidation();

        // Validate full name
        setFullNameValidation();

        // Terms and conditions button
        view.getTermsButton().addActionListener(e -> {
            termsAccepted = !termsAccepted;
            view.getTermsButton().setText(
                    termsAccepted ? "✓" : ""
            );
        });

        // Signup button
        view.getSignUpButton().addActionListener(e -> registerUser());

        // Google page navigation
        view.getGoogleButton().addActionListener(e -> {
            new ContinuewithGooglefram().setVisible(true);
            view.dispose();
        });

        // Login page navigation
        view.getLoginButton().addActionListener(e -> {
            new LoginFram().setVisible(true);
            view.dispose();
        });
    }

    // REGISTER USER
    private void registerUser() {

        String name = view.getFullNameField().getText().trim();
        String email = view.getEmailField().getText().trim();

        String phone = view.getPhoneNumberField().getText()
                .replace("+977", "")
                .replaceAll("[^0-9]", "")
                .trim();

        String password = new String(
                view.getPasswordField().getPassword()
        );

        String confirmPassword = new String(
                view.getConfirmPasswordField().getPassword()
        );

        String result = register(
                name, email, phone,
                password, confirmPassword,
                termsAccepted
        );

        if (result.equals("SUCCESS")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Account Created Successfully!\nWelcome to NexaCart."
            );

            new LoginFram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    result,
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // REGISTRATION VALIDATION
    public String register(
            String name,
            String email,
            String phone,
            String password,
            String confirmPassword,
            boolean accepted) {

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || password == null || password.isEmpty()
                || confirmPassword == null
                || confirmPassword.isEmpty()) {

            return "Please fill in all fields!";
        }

        name = name.trim();
        email = email.trim();
        phone = phone.trim();

         if (!name.matches("^[A-Za-z]+(?: [A-Za-z]+)*$")) {
    return "Please enter a valid name using letters only!";
}

        if (!email.matches(
        "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$")) {

    return "Please enter a valid Gmail address!";
}

        if (!phone.matches("[0-9]{10}")) {
            return "Enter a valid 10-digit phone number!";
        }
if (password.length() < 8) {
    return "Password must contain at least 8 characters!";
}

if (!password.matches(".*[A-Z].*")
        || !password.matches(".*[a-z].*")
        || !password.matches(".*[0-9].*")
        || !password.matches(".*[@#$%!&*].*")) {

    return "Password must contain uppercase, lowercase, a number and a special character (@#$%!&*)!";
}
        if (!password.equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        if (!accepted) {
            return "Please accept Terms and Conditions!";
        }

        if (userDAO.emailExists(email)) {
            return "This email is already registered!";
        }

        if (userDAO.phoneExists(phone)) {
            return "This phone number is already registered!";
        }

        User user = new User(name, email, phone, password);

        if (userDAO.registerUser(user)) {
            return "SUCCESS";
        }

        return "Registration failed! Check your database connection.";
    }

    // FULL NAME: LETTERS AND SPACES ONLY
    private void setFullNameValidation() {

        ((AbstractDocument) view.getFullNameField().getDocument())
                .setDocumentFilter(new DocumentFilter() {

            @Override
            public void insertString(FilterBypass fb, int offset,
                    String text, AttributeSet attr)
                    throws BadLocationException {

                if (text != null && text.matches("[a-zA-Z ]+")) {
                    fb.insertString(offset, text, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset,
                    int length, String text, AttributeSet attr)
                    throws BadLocationException {

                if (text == null || text.isEmpty()) {
                    fb.replace(offset, length, text, attr);
                } else if (text.matches("[a-zA-Z ]+")) {
                    fb.replace(offset, length, text, attr);
                }
            }
        });
    }

   // PHONE: FIXED +977 PREFIX AND MAXIMUM 10 DIGITS
private void setPhoneNumberValidation() {

    ((AbstractDocument) view.getPhoneNumberField().getDocument())
            .setDocumentFilter(new DocumentFilter() {

        private final String PREFIX = "+977 ";

        @Override
        public void insertString(FilterBypass fb, int offset,
                String text, AttributeSet attr)
                throws BadLocationException {

            if (text == null || !text.matches("[0-9]+")) {
                return;
            }

            if (offset < PREFIX.length()) {
                return;
            }

            int currentDigits =
                    fb.getDocument().getLength() - PREFIX.length();

            if (currentDigits + text.length() <= 10) {
                fb.insertString(offset, text, attr);
            }
        }

        @Override
        public void replace(FilterBypass fb, int offset,
                int length, String text, AttributeSet attr)
                throws BadLocationException {

            if (offset < PREFIX.length()) {
                return;
            }

            if (text == null) {
                text = "";
            }

            if (!text.matches("[0-9]*")) {
                return;
            }

            int currentDigits =
                    fb.getDocument().getLength() - PREFIX.length();

            int selectedDigits = Math.min(
                    length,
                    Math.max(0, currentDigits - (offset - PREFIX.length()))
            );

            if (currentDigits - selectedDigits + text.length() <= 10) {
                fb.replace(offset, length, text, attr);
            }
        }

        @Override
        public void remove(FilterBypass fb, int offset,
                int length) throws BadLocationException {

            if (offset >= PREFIX.length()) {
                fb.remove(offset, length);
            }
        }
    });

    view.getPhoneNumberField().setCaretPosition(5);
}
}
