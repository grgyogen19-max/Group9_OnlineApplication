
package controller;

import dao.UserDAO;
import model.User;
import view.LoginFram;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class LoginController implements ActionListener {

    private final LoginFram view;
    private final UserDAO userDAO;

    // Admin email
    private static final String ADMIN_EMAIL =
            "onlineshoppingnexcart@gmail.com";

    // Admin password
    // Replace this value with your own password
    private static final String ADMIN_PASSWORD =
            "Group9@nexacart";

    public LoginController(LoginFram view) {

        this.view = view;
        this.userDAO = new UserDAO();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String email = view.getEmail();
        String password = view.getPassword();

        // Check empty fields
        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter email and password!"
            );
            return;
        }

        email = email.trim();

        // Validate email format
        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid email!"
            );
            return;
        }

        // ADMIN LOGIN
        if (email.equalsIgnoreCase(ADMIN_EMAIL)) {

            if (password.equals(ADMIN_PASSWORD)) {

                JOptionPane.showMessageDialog(
                        view,
                        "Hello Chief, Welcome to NexaCart!"
                );

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "Invalid email or password!",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );
            }

            return;
        }

        // NORMAL USER LOGIN
        User user = userDAO.loginUser(email, password);

        if (user != null) {

            JOptionPane.showMessageDialog(
                    view,
                    "Welcome to NexaCart!"
            );

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "Invalid email or password!",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
