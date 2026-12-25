package controller;

import model.ShoppingCartModel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import java.text.DecimalFormat;
import view.PaymentsforUser;
import view.UserWishlistFrame;
import view.UserprofileFrame;
import view.DashboradForUserFrame;
import view.LoginFram;
import javax.swing.JFrame;


public class ShoppingCartController {

    private final ShoppingCartModel model;

    private final JLabel[] quantityLabels;
    private final JLabel[] priceLabels;

    private final JLabel subtotalLabel;
    private final JLabel deliveryLabel;
    private final JLabel discountLabel;
    private final JLabel totalLabel;

    private final DecimalFormat format =
            new DecimalFormat("#,##0.00");

    public ShoppingCartController(
            JLabel[] quantityLabels,
            JLabel[] priceLabels,
            JLabel subtotalLabel,
            JLabel deliveryLabel,
            JLabel discountLabel,
            JLabel totalLabel) {

        model = new ShoppingCartModel(799, 129, 249, 0);

        this.quantityLabels = quantityLabels;
        this.priceLabels = priceLabels;
        this.subtotalLabel = subtotalLabel;
        this.deliveryLabel = deliveryLabel;
        this.discountLabel = discountLabel;
        this.totalLabel = totalLabel;

        updateCart();
    }

    public void increaseQuantity(int index) {
        model.increaseQuantity(index);
        updateCart();
    }

    public void decreaseQuantity(int index) {
        model.decreaseQuantity(index);
        updateCart();
    }

    public void removeProduct(int index) {
        model.removeProduct(index);
        updateCart();
    }

    public void increaseIphone() {
        increaseQuantity(0);
    }

    public void decreaseIphone() {
        decreaseQuantity(0);
    }

    public void increaseEarbuds() {
        increaseQuantity(1);
    }

    public void decreaseEarbuds() {
        decreaseQuantity(1);
    }

    public void increaseWatch() {
        increaseQuantity(2);
    }

    public void decreaseWatch() {
        decreaseQuantity(2);
    }

    public boolean applyCoupon(String code) {
        boolean valid = model.applyCoupon(code);

        if (valid) {
            updateCart();
        }

        return valid;
    }

    public void handleCoupon(String code) {

        if (applyCoupon(code)) {

            JOptionPane.showMessageDialog(
                    null, "Coupon applied successfully!");

        } else {

            JOptionPane.showMessageDialog(
                    null, "Invalid coupon code!");
        }
    }

    public void updateCart() {

        for (int i = 0; i < 3; i++) {

            quantityLabels[i].setText(
                    String.valueOf(model.getQuantity(i)));

            priceLabels[i].setText(
                    "$" + format.format(model.getProductTotal(i)));
        }

        subtotalLabel.setText(
                "$" + format.format(model.getSubtotal()));

        deliveryLabel.setText(
                model.getDeliveryCharge() == 0
                ? "Free"
                : "$" + format.format(model.getDeliveryCharge()));

        discountLabel.setText(
                "$" + format.format(model.getDiscount()));

        totalLabel.setText(
                "$" + format.format(model.getTotal()));
    }
public void checkout(javax.swing.JFrame cartPage) {

    if (model.getSubtotal() == 0) {
        JOptionPane.showMessageDialog(
            cartPage, "Your shopping cart is empty!");
        return;
    }

    PaymentsforUser paymentPage = new PaymentsforUser(model);

    paymentPage.setLocationRelativeTo(null);
    paymentPage.setVisible(true);

    cartPage.dispose();
}
public void openWishlist(JFrame currentPage) {
    new UserWishlistFrame().setVisible(true);
    currentPage.dispose();
}

public void openAccount(JFrame currentPage) {
    new UserprofileFrame().setVisible(true);
    currentPage.dispose();
}

public void continueShopping(JFrame currentPage) {
new DashboradForUserFrame().setVisible(true);
    currentPage.dispose();
}

public void logout(JFrame currentPage) {
    int choice = JOptionPane.showConfirmDialog(
        currentPage,
        "Are you sure you want to logout?",
        "Logout",
        JOptionPane.YES_NO_OPTION
    );

    if (choice == JOptionPane.YES_OPTION) {
        new LoginFram().setVisible(true);
        currentPage.dispose();
    }
}
}