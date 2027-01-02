
package controller;

import dao.CouponDAO;
import model.Coupon;
import view.CouponADMIN;

import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CouponController {

    private final CouponADMIN view;
    private final CouponDAO couponDAO;

    public CouponController(CouponADMIN view) {

        this.view = view;
        this.couponDAO = new CouponDAO();

        loadCoupons();

        view.getAddCouponsButton().addActionListener(e -> {
            showAddCouponPopup();
        });
    }

    public void loadCoupons() {

        DefaultTableModel model =
                (DefaultTableModel) view.getCouponsTable().getModel();

        model.setRowCount(0);

        List<Coupon> coupons = couponDAO.getAllCoupons();

        int serialNumber = 1;

        for (Coupon coupon : coupons) {

            model.addRow(new Object[]{
                serialNumber++,
                coupon.getPromoCode(),
                coupon.getDiscount(),
                coupon.getType(),
                coupon.getMinOrders(),
                coupon.getExpiryDate(),
                coupon.getStatus()
            });
        }
    }

    private void showAddCouponPopup() {

        JTextField promoCodeField = new JTextField();
        JTextField discountField = new JTextField();
        JComboBox<String> typeComboBox =
                new JComboBox<>(new String[]{"Percentage", "Fixed"});
        JTextField minOrdersField = new JTextField();
        JTextField expiryDateField = new JTextField();
        JComboBox<String> statusComboBox =
                new JComboBox<>(new String[]{"Active", "Inactive"});

        Object[] fields = {
            "Promo Code:", promoCodeField,
            "Discount:", discountField,
            "Discount Type:", typeComboBox,
            "Minimum Order Amount:", minOrdersField,
            "Expiry Date (YYYY-MM-DD):", expiryDateField,
            "Status:", statusComboBox
        };

        int result = JOptionPane.showConfirmDialog(
                view,
                fields,
                "Add New Coupon",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String promoCode = promoCodeField.getText().trim();
            double discount = Double.parseDouble(
                    discountField.getText().trim()
            );

            String type = typeComboBox.getSelectedItem().toString();

            double minOrders = Double.parseDouble(
                    minOrdersField.getText().trim()
            );

            java.sql.Date expiryDate = java.sql.Date.valueOf(
                    expiryDateField.getText().trim()
            );

            String status = statusComboBox.getSelectedItem().toString();

            if (promoCode.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Enter promo code.");
                return;
            }

            Coupon coupon = new Coupon();
            coupon.setPromoCode(promoCode);
            coupon.setDiscount(discount);
            coupon.setType(type);
            coupon.setMinOrders(minOrders);
            coupon.setExpiryDate(expiryDate);
            coupon.setStatus(status);

            if (couponDAO.addCoupon(coupon)) {

                JOptionPane.showMessageDialog(
                        view,
                        "Coupon added successfully!"
                );

                loadCoupons();

            } else {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to add coupon."
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Please enter valid numbers and expiry date (YYYY-MM-DD)."
            );
        }
    }
}
