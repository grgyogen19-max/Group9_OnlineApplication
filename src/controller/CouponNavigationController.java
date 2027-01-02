package controller;

import javax.swing.JFrame;
import javax.swing.JButton;

import view.Couponsforuser_Activebutton;
import view.Couponsforuser_usedbutton;
import view.Couponsforuser_Expiredbutton;

public class CouponNavigationController {

    private final JFrame currentPage;

    public CouponNavigationController(
            JFrame currentPage,
            JButton activeButton,
            JButton usedButton,
            JButton expiredButton) {

        this.currentPage = currentPage;

        activeButton.addActionListener(e -> openActive());
        usedButton.addActionListener(e -> openUsed());
        expiredButton.addActionListener(e -> openExpired());
    }

    private void openPage(JFrame page) {
        page.setLocationRelativeTo(null);
        page.setVisible(true);
        currentPage.dispose();
    }

    private void openActive() {
        openPage(new Couponsforuser_Activebutton());
    }

    private void openUsed() {
        openPage(new Couponsforuser_usedbutton());
    }

    private void openExpired() {
        openPage(new Couponsforuser_Expiredbutton());
    }
}