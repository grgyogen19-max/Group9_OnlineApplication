
package controller;

import javax.swing.JFrame;
import javax.swing.JButton;

import view.Dashboardforadmin;
import view.productsforADMIN;
import view.orderAdmin;
import view.CouponADMIN;
import view.ReturnAdmin;
import view.UsersADMIN;
import view.PaymentsADMIN;
import view.ReportsAdmin;
import view.ADMINPROFILE;
import view.SettingsAdmin;
import view.LoginFram;

public class AdminNavigationController {

    private final JFrame currentView;

    public AdminNavigationController(
            JFrame currentView,
            JButton dashboardButton,
            JButton productButton,
            JButton ordersButton,
            JButton couponsButton,
            JButton returnsButton,
            JButton usersButton,
            JButton paymentsButton,
            JButton reportsButton,
            JButton profileButton,
            JButton settingsButton,
            JButton logoutButton) {

        this.currentView = currentView;

        dashboardButton.addActionListener(e ->
                openPage(new Dashboardforadmin()));

        productButton.addActionListener(e ->
                openPage(new productsforADMIN()));

        ordersButton.addActionListener(e ->
                openPage(new orderAdmin()));

        couponsButton.addActionListener(e ->
                openPage(new CouponADMIN()));

        returnsButton.addActionListener(e ->
                openPage(new ReturnAdmin()));

        usersButton.addActionListener(e ->
                openPage(new UsersADMIN()));

        paymentsButton.addActionListener(e ->
                openPage(new PaymentsADMIN()));

        reportsButton.addActionListener(e ->
                openPage(new ReportsAdmin()));

        profileButton.addActionListener(e ->
                openPage(new ADMINPROFILE()));

        settingsButton.addActionListener(e ->
                openPage(new SettingsAdmin()));

        logoutButton.addActionListener(e ->
                openPage(new LoginFram()));
    }

    private void openPage(JFrame nextPage) {

        nextPage.setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        nextPage.setLocationRelativeTo(currentView);
        nextPage.setVisible(true);

        // Close the previous page after opening the new page.
        currentView.dispose();
    }
}
