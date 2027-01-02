
package controller;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPopupMenu;
import javax.swing.JMenuItem;

import view.Dashboardforuser;
import view.Categoriesforusers;
import view.ProductFeatureNew;
import view.Shoppingcartforuser;
import view.Whislistforuserframe;
import view.OrderDetailsforuser;
import view.Couponsforuser_Activebutton;
import view.ReturnandRefundsforuser;
import view.UserprofileFrame;
import view.Settingforuser;
import view.LoginFram;

public class CustomerNavigationController {

    private final JFrame currentPage;
    private final JButton notificationButton;

    public CustomerNavigationController(
            JFrame currentPage,
            JButton dashboard,
            JButton categories,
            JButton products,
            JButton cart,
            JButton wishlist,
            JButton orders,
            JButton coupons,
            JButton returns,
            JButton profile,
            JButton settings,
            JButton logout,
            JButton notifications,
            JButton account,
            JButton headerCart) {

        this.currentPage = currentPage;
        this.notificationButton = notifications;

        dashboard.addActionListener(e -> openDashboard());
        categories.addActionListener(e -> openCategories());
        products.addActionListener(e -> openProducts());
        cart.addActionListener(e -> openCart());
        wishlist.addActionListener(e -> openWishlist());
        orders.addActionListener(e -> openOrders());
        coupons.addActionListener(e -> openCoupons());
        returns.addActionListener(e -> openReturns());

        profile.addActionListener(e -> openProfile());
        settings.addActionListener(e -> openSettings());

        logout.addActionListener(e -> logout());

        notifications.addActionListener(e -> showNotifications());
        account.addActionListener(e -> openProfile());
        headerCart.addActionListener(e -> openCart());
    }

    private void openPage(JFrame page) {
        page.setLocationRelativeTo(null);
        page.setVisible(true);
        currentPage.dispose();
    }

    private void openDashboard() {
        openPage(new Dashboardforuser());
    }

    private void openCategories() {
        openPage(new Categoriesforusers());
    }

    private void openProducts() {
        openPage(new ProductFeatureNew());
    }

    private void openCart() {
        openPage(new Shoppingcartforuser());
    }

    private void openWishlist() {
        openPage(new Whislistforuserframe());
    }

    private void openOrders() {
        openPage(new OrderDetailsforuser());
    }

    private void openCoupons() {
        openPage(new Couponsforuser_Activebutton());
    }

    private void openReturns() {
        openPage(new ReturnandRefundsforuser());
    }

    private void openProfile() {
        openPage(new UserprofileFrame());
    }

    private void openSettings() {
        openPage(new Settingforuser());
    }

    private void logout() {

    int choice = javax.swing.JOptionPane.showConfirmDialog(
            currentPage,
            "Are you sure you want to logout?",
            "Confirm Logout",
            javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (choice == javax.swing.JOptionPane.YES_OPTION) {

        LoginFram login = new LoginFram();
        login.setLocationRelativeTo(null);
        login.setVisible(true);

        currentPage.dispose();
    }
}

    private void showNotifications() {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title = new JMenuItem("Notifications");
        title.setEnabled(false);

        popup.add(title);
        popup.addSeparator();

        popup.add(new JMenuItem("No new notifications yet."));

        popup.show(
            notificationButton,
            0,
            notificationButton.getHeight()
        );
    }
}
