
package controller;

import dao.CouponDAO;
import model.Coupon;
import model.UserSession;
import view.Couponsforuser_usedbutton;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CustomerUsedCouponController {

    private final Couponsforuser_usedbutton view;
    private final CouponDAO couponDAO;

    public CustomerUsedCouponController(
            Couponsforuser_usedbutton view) {

        this.view = view;
        this.couponDAO = new CouponDAO();

        loadUsedCoupons();
    }

    public void loadUsedCoupons() {

        JPanel panel = view.getUsedCouponsPanel();

        panel.removeAll();
        panel.setLayout(new GridLayout(0, 1, 10, 10));

        if (!UserSession.isLoggedIn()) {
            panel.add(new JLabel("Please log in to view used coupons."));
            panel.revalidate();
            panel.repaint();
            return;
        }

        int userId = UserSession.getCurrentUser().getId();

        List<Coupon> coupons =
                couponDAO.getUsedCouponsByUserId(userId);

        int count = 0;

        for (Coupon coupon : coupons) {

            JPanel card = new JPanel();
            card.setLayout(new GridLayout(0, 1, 5, 5));
            card.setBackground(Color.WHITE);
            card.setBorder(
                    BorderFactory.createLineBorder(Color.GRAY)
            );
            card.setPreferredSize(new Dimension(500, 130));

            JLabel code = new JLabel(
                    "Promo Code: " + coupon.getPromoCode()
            );

            JLabel discount = new JLabel(
                    "Discount: " + coupon.getDiscount()
                    + " " + coupon.getType()
            );

            JLabel minimum = new JLabel(
                    "Minimum Order: Rs. " + coupon.getMinOrders()
            );

            JLabel expiry = new JLabel(
                    "Expiry Date: " + coupon.getExpiryDate()
            );

            card.add(code);
            card.add(discount);
            card.add(minimum);
            card.add(expiry);

            panel.add(card);
            count++;
        }

        if (count == 0) {
            panel.add(new JLabel("You have not used any coupons yet."));
        }

        panel.revalidate();
        panel.repaint();
    }
}
