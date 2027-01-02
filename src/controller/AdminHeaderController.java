package controller;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import view.ADMINPROFILE;

public class AdminHeaderController {

    private final JFrame parent;

    public AdminHeaderController(
            JFrame parent,
            JButton accountButton,
            JButton notificationButton) {

        this.parent = parent;

        // Account button
        accountButton.addActionListener(e -> openAdminProfile());

        // Notification button
        notificationButton.addActionListener(e ->
                showNotifications());
    }
private void openAdminProfile() {

    ADMINPROFILE profile = new ADMINPROFILE();
    profile.setLocationRelativeTo(parent);
    profile.setVisible(true);

    parent.dispose();
}
   

    private void showNotifications() {

        JOptionPane.showMessageDialog(
                parent,
                "No new notifications yet.",
                "Admin Notifications",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}