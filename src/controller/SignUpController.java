package controller;

import dao.UserDAO;
import model.SignUpModel;
import model.User;

import view.SingnUpFram;
import view.LoginFram;
import view.ContinuewithGooglefram;

import javax.swing.JOptionPane;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class SignUpController {

    private final SingnUpFram view;
    private final UserDAO userDAO;

    private boolean termsAccepted = false;

    public SignUpController(SingnUpFram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        view.getPhoneNumberField().setText("+977 ");

        setPhoneNumberValidation();
        setFullNameValidation();

        view.getTermsButton().addActionListener(e -> {

            termsAccepted = !termsAccepted;

            view.getTermsButton().setText(
                    termsAccepted ? "✓" : ""
            );
        });
    }

    public void registerUser() {

        SignUpModel signUpModel = new SignUpModel(
                view.getFullNameField().getText().trim(),
                view.getEmailField().getText().trim(),
                view.getPhoneNumberField()
                        .getText()
                        .replace("+977", "")
                        .replaceAll("[^0-9]", "")
                        .trim(),
                new String(view.getPasswordField().getPassword()),
                new String(view.getConfirmPasswordField().getPassword()),
                termsAccepted
        );

        String validationMessage = validateRegistration(signUpModel);

        if (validationMessage != null) {

            JOptionPane.showMessageDialog(
                    view,
                    validationMessage,
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        User user = new User(
                signUpModel.getName().trim(),
                signUpModel.getEmail().trim(),
                signUpModel.getPhone().trim(),
                signUpModel.getPassword()
        );

        if (userDAO.registerUser(user)) {

            JOptionPane.showMessageDialog(
                    view,
                    "Account Created Successfully!\n"
                    + "Welcome to NexaCart."
            );

            openLogin();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Registration failed! Check your database connection.",
                    "Registration Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private String validateRegistration(SignUpModel model) {

        String name = model.getName();
        String email = model.getEmail();
        String phone = model.getPhone();
        String password = model.getPassword();
        String confirmPassword = model.getConfirmPassword();

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phone == null || phone.trim().isEmpty()
                || password == null || password.isEmpty()
                || confirmPassword == null || confirmPassword.isEmpty()) {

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

        if (password.length() < 8
                || !password.matches(".*[A-Z].*")
                || !password.matches(".*[a-z].*")
                || !password.matches(".*[0-9].*")
                || !password.matches(".*[@#$%!&*].*")) {

            return "Password must contain at least 8 characters, "
                    + "uppercase, lowercase, number and special character!";
        }

        if (!password.equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        if (!model.isTermsAccepted()) {
            return "Please accept Terms and Conditions!";
        }

        if (userDAO.emailExists(email)) {
            return "This email is already registered!";
        }

        if (userDAO.phoneExists(phone)) {
            return "This phone number is already registered!";
        }

        return null;
    }

    public void openGoogleLogin() {

        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    public void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    private void setFullNameValidation() {

        ((AbstractDocument) view.getFullNameField()
                .getDocument()).setDocumentFilter(
                new DocumentFilter() {

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text != null && text.matches("[a-zA-Z ]+")) {
                    fb.insertString(offset, text, attr);
                }
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text == null || text.isEmpty()
                        || text.matches("[a-zA-Z ]+")) {

                    fb.replace(offset, length, text, attr);
                }
            }
        });
    }

    private void setPhoneNumberValidation() {

        ((AbstractDocument) view.getPhoneNumberField()
                .getDocument()).setDocumentFilter(
                new DocumentFilter() {

            private final String PREFIX = "+977 ";

            @Override
            public void insertString(
                    FilterBypass fb,
                    int offset,
                    String text,
                    AttributeSet attr)
                    throws BadLocationException {

                if (text == null || !text.matches("[0-9]+")) {
                    return;
                }

                if (offset < PREFIX.length()) {
                    return;
                }

                int currentDigits =
                        fb.getDocument().getLength()
                        - PREFIX.length();

                if (currentDigits + text.length() <= 10) {
                    fb.insertString(offset, text, attr);
                }
            }

            @Override
            public void replace(
                    FilterBypass fb,
                    int offset,
                    int length,
                    String text,
                    AttributeSet attr)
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
                        fb.getDocument().getLength()
                        - PREFIX.length();

                int selectedDigits = Math.min(
                        length,
                        Math.max(
                                0,
                                currentDigits
                                - (offset - PREFIX.length())
                        )
                );

                if (currentDigits - selectedDigits
                        + text.length() <= 10) {

                    fb.replace(offset, length, text, attr);
                }
            }

            @Override
            public void remove(
                    FilterBypass fb,
                    int offset,
                    int length)
                    throws BadLocationException {

                if (offset >= PREFIX.length()) {
                    fb.remove(offset, length);
                }
            }
        });

        view.getPhoneNumberField().setCaretPosition(5);
    }
}