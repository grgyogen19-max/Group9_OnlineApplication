
package controller;

import dao.UserDAO;
import model.User;

public class SignUpController {

    private final UserDAO userDAO = new UserDAO();

    public String register(
            String name,
            String email,
            String phone,
            String password,
            String confirmPassword,
            boolean accepted) {

        if (name.isEmpty() || email.isEmpty()
                || phone.isEmpty() || password.isEmpty()
                || confirmPassword.isEmpty()) {

            return "Please fill in all fields!";
        }

        if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            return "Please enter a valid email!";
        }

        if (!phone.matches("[0-9]{10}")) {

            return "Enter a valid 10-digit phone number!";
        }

        if (password.length() < 6) {

            return "Password must contain at least 6 characters!";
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

        User user = new User(
                name, email, phone, password
        );

        if (userDAO.registerUser(user)) {
            return "SUCCESS";
        }

        return "Registration failed! Check your database connection.";
    }
}
