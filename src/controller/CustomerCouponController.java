
package controller;

import dao.CouponDAO;
import model.Coupon;
import view.Couponsforuser_Activebutton;

import java.time.LocalDate;
import java.util.List;
import javax.swing.*;
import java.awt.*;

public class CustomerCouponController {

    private final Couponsforuser_Activebutton view;
    private final CouponDAO couponDAO;

    public CustomerCouponController(Couponsforuser_Activebutton view) {

        this.view = view;
        this.couponDAO = new CouponDAO();

        loadActiveCoupons();
    }

    public void loadActiveCoupons() {

        JPanel panel = view.getActiveCouponsPanel();

        panel.removeAll();
        panel.setLayout(new GridLayout(0, 1, 10, 10));

        List<Coupon> coupons = couponDAO.getAllCoupons();

        int count = 0;

        for (Coupon coupon : coupons) {

            boolean active = "Active".equalsIgnoreCase(coupon.getStatus());
            boolean notExpired = coupon.getExpiryDate() != null
                    && !coupon.getExpiryDate().toLocalDate()
                            .isBefore(LocalDate.now());

            if (active && notExpired) {

                JPanel card = new JPanel();
                card.setLayout(new GridLayout(0, 1, 5, 5));
                card.setBackground(Color.WHITE);
                card.setBorder(BorderFactory.createLineBorder(Color.GRAY));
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
        }

        if (count == 0) {
            panel.add(new JLabel("No active coupons available."));
        }

        panel.revalidate();
        panel.repaint();
    }
}
