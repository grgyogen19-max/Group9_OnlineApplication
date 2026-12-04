package group9_onlineapplication;

import view.LoginFram;
import javax.swing.SwingUtilities;

public class Group9_OnlineApplication {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            LoginFram login = new LoginFram();
            login.setVisible(true);
        });

    }
}