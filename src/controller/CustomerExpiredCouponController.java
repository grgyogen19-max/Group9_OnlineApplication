
package controller;

import dao.CouponDAO;
import model.Coupon;
import view.Couponsforuser_Expiredbutton;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CustomerExpiredCouponController {

    private final Couponsforuser_Expiredbutton view;
    private final CouponDAO couponDAO;

    public CustomerExpiredCouponController(
            Couponsforuser_Expiredbutton view) {

        this.view = view;
        this.couponDAO = new CouponDAO();

        loadExpiredCoupons();
    }

    public void loadExpiredCoupons() {

        JPanel panel = view.getExpiredCouponsPanel();

        panel.removeAll();
        panel.setLayout(new GridLayout(0, 1, 10, 10));

        List<Coupon> coupons = couponDAO.getExpiredCoupons();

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
                    "Expired On: " + coupon.getExpiryDate()
            );

            JLabel status = new JLabel("Status: Expired");

            card.add(code);
            card.add(discount);
            card.add(minimum);
            card.add(expiry);
            card.add(status);

            panel.add(card);
            count++;
        }

        if (count == 0) {
            panel.add(new JLabel("No expired coupons available."));
        }

        panel.revalidate();
        panel.repaint();
    }
}
