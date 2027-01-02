package controller;

import dao.UserDAO;
import model.LoginModel;
import model.User;
import model.UserSession;

import view.LoginFram;
import view.SingnUpFram;
import view.ContinuewithGooglefram;
import view.ForgotpasswordwithemailFram;
import view.Dashboardforadmin;
import view.Dashboardforuser;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginController implements ActionListener {

    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    private static final String ADMIN_PASSWORD =
            "Group9@nexacart";

    private final LoginFram view;
    private final UserDAO userDAO;

    private boolean rememberMe = false;

    public LoginController(LoginFram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        view.getRememberMeButton().addActionListener(e -> {
            rememberMe = !rememberMe;
            view.setRememberMeDisplay(rememberMe);
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        LoginModel credentials = new LoginModel(
                view.getEmail(),
                view.getPassword()
        );

        String email = credentials.getEmail();
        String password = credentials.getPassword();

        if (!areFieldsFilled(email, password)) {
            showMessage("Please enter email and password!");
            return;
        }

        email = email.trim();

        credentials.setEmail(email);

        if (!isValidEmail(email)) {
            showError("Please enter a valid email!");
            return;
        }

        if (isAdminEmail(email)) {

            if (isAdmin(email, password)) {

                UserSession.clearSession();

                showMessage("Hello Chief, Welcome to NexaCart!");

                new Dashboardforadmin().setVisible(true);
                view.dispose();

            } else {
                showError("Invalid email or password!");
            }

            return;
        }

        User user = userDAO.loginUser(
                credentials.getEmail(),
                credentials.getPassword()
        );

        if (user == null) {
            showError("Invalid email or password!");
            return;
        }

        if (!"Active".equalsIgnoreCase(user.getStatus())) {
            showError(
                    "Your account is inactive. Please contact the administrator."
            );
            return;
        }

        if ("Admin".equalsIgnoreCase(user.getRole())) {

            UserSession.setCurrentUser(user);

            showMessage(
                    "Welcome Admin, " + user.getFullName() + "!"
            );

            new Dashboardforadmin().setVisible(true);
            view.dispose();

            return;
        }

        if ("Customer".equalsIgnoreCase(user.getRole())) {

            UserSession.setCurrentUser(user);

            showMessage("Welcome to NexaCart!");

            new Dashboardforuser().setVisible(true);
            view.dispose();

        } else {
            showError(
                    "Your account has an invalid role. Contact the administrator."
            );
        }
    }

    private boolean areFieldsFilled(String email, String password) {

        return email != null
                && !email.trim().isEmpty()
                && password != null
                && !password.isEmpty();
    }

    private boolean isValidEmail(String email) {

        return email != null
                && email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"
                );
    }

    private boolean isAdminEmail(String email) {

        return email != null
                && email.equalsIgnoreCase(ADMIN_EMAIL);
    }

    private boolean isAdmin(String email, String password) {

        return email != null
                && password != null
                && email.equalsIgnoreCase(ADMIN_EMAIL)
                && password.equals(ADMIN_PASSWORD);
    }

    public void openGoogleLogin() {

        new ContinuewithGooglefram().setVisible(true);
        view.dispose();
    }

    public void openForgotPassword() {

        new ForgotpasswordwithemailFram().setVisible(true);
        view.dispose();
    }

    public void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }

    private void showMessage(String message) {

        JOptionPane.showMessageDialog(view, message);
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                view,
                message,
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }
}