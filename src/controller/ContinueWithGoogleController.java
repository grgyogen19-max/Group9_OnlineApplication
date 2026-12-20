
package controller;

import dao.UserDAO;
import view.ContinuewithGooglefram;
import view.LoginFram;
import view.SingnUpFram;
import javax.swing.JOptionPane;
import org.netbeans.lib.awtextra.AbsoluteConstraints;

public class ContinueWithGoogleController {

    private final ContinuewithGooglefram view;
    private final UserDAO userDAO;

    public ContinueWithGoogleController(ContinuewithGooglefram view) {

        this.view = view;
        this.userDAO = new UserDAO();

        // Use another account button
        view.getUseAnotherAccountButton().addActionListener(e -> {

            // Hide first original account field
            view.getAccountLabel1().setVisible(false);

            // Show second original account field
            view.getAccountLabel2().setVisible(true);

          // Move second account field below the email input
view.getContentPane().remove(view.getAccountLabel2());

view.getContentPane().add(
        view.getAccountLabel2(),
        new AbsoluteConstraints(230, 220, 280, 50)
);

// Move new email input field to the upper position
view.getContentPane().remove(view.getAnotherEmailField());

view.getContentPane().add(
        view.getAnotherEmailField(),
        new AbsoluteConstraints(230, 160, 280, 50)
);

            view.getAnotherEmailField().setVisible(true);
            view.getAnotherEmailField().requestFocusInWindow();

            // Keep Use another account button visible
            view.getUseAnotherAccountButton().setVisible(true);

            view.revalidate();
            view.repaint();
        });

        // Continue button
        view.getContinueButton().addActionListener(e -> checkEmail());

        // Login button
        view.getLoginButton().addActionListener(e -> {
            new LoginFram().setVisible(true);
            view.dispose();
        });
    }

    // Check entered email
    private void checkEmail() {

        String email = view.getAnotherEmailField().getText().trim();

        if (email.isEmpty()) {
            JOptionPane.showMessageDialog(view,
                    "Please enter your email address.");
            return;
        }

        if (!email.matches(
                "^[A-Za-z0-9][A-Za-z0-9._%+-]*@gmail\\.com$")) {

            JOptionPane.showMessageDialog(view,
                    "Please enter a valid Gmail address!");
            return;
        }

        if (userDAO.emailExists(email)) {

            JOptionPane.showMessageDialog(view,
                    "Email found! Please log in to your NexaCart account.");

            new LoginFram().setVisible(true);
            view.dispose();

        } else {

            JOptionPane.showMessageDialog(view,
                    "This email is not registered. Please create a NexaCart account.");

            new SingnUpFram().setVisible(true);
            view.dispose();
        }
    }
}
