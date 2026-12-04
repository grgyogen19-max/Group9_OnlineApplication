
package controller;

import dao.UserDAO;
import model.User;

public class LoginController {

    private final UserDAO userDAO = new UserDAO();

    public User login(String email, String password) {

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            return null;
        }

        return userDAO.loginUser(
                email.trim(), password
        );
    }
}
