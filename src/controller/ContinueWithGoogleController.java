package controller;

import dao.UserDAO;
import model.ContinueWithGoogleModel;

import view.ContinuewithGooglefram;
import view.LoginFram;
import view.SingnUpFram;

import javax.swing.JOptionPane;

public class ContinueWithGoogleController {

    private final ContinuewithGooglefram view;
    private final ContinueWithGoogleModel model;
    private final UserDAO userDAO;

    public ContinueWithGoogleController(ContinuewithGooglefram view) {

        this.view = view;
        this.model = new ContinueWithGoogleModel();
        this.userDAO = new UserDAO();

        view.getUseAnotherAccountButton()
                .addActionListener(e -> showAnotherAccount());

        view.getContinueButton()
                .addActionListener(e -> checkEmail());

        view.getLoginButton()
                .addActionListener(e -> openLogin());
    }

    private void showAnotherAccount() {
        view.showAnotherAccountInput();
    }

    private void checkEmail() {

        model.setEmail(
                view.getAnotherEmailField().getText().trim());

        if (model.getEmail().isEmpty()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter your email address.");

            return;
        }

        if (!model.isValidGmail()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter a valid Gmail address!",
                    "Invalid Email",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        if (userDAO.emailExists(model.getEmail())) {

            JOptionPane.showMessageDialog(
                    view,
                    "Email found! Please log in to your NexaCart account.");

            openLogin();

        } else {

            JOptionPane.showMessageDialog(
                    view,
                    "This email is not registered. "
                    + "Please create a NexaCart account.");

            openSignup();
        }
    }

    private void openLogin() {

        new LoginFram().setVisible(true);
        view.dispose();
    }

    private void openSignup() {

        new SingnUpFram().setVisible(true);
        view.dispose();
    }
}