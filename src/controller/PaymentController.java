package controller;

import view.Dashboardforuser;
import view.PaymentsforUser;
import view.ConfirmforUser;
import java.util.ArrayList;
import dao.CouponDAO;
import dao.RecentOrderDAO;
import dao.CartDAO;

import model.Coupon;
import model.RecentOrderModel;
import model.CartItem;
import model.Product;
import model.User;
import model.UserSession;
import model.ShippingInfo;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PaymentController {

    private final PaymentsforUser view;
    private String selectedMethod = "";

    private Product checkoutProduct;
    private String checkoutColour = "";
    private int checkoutQuantity = 1;

    private double totalAmount = 0;
    private double subtotalAmount = 0;
    private double appliedDiscount = 0;

    private int appliedCouponId = -1;
    private String appliedPromoCode = null;

    private final CouponDAO couponDAO = new CouponDAO();
    private final RecentOrderDAO orderDAO = new RecentOrderDAO();

    public PaymentController(PaymentsforUser view) {

        this.view = view;

        attachListeners();
        loadCartOrderSummary();
    }

    public PaymentController(
            PaymentsforUser view,
            Product product,
            String colour,
            int quantity) {

        this.view = view;
        this.checkoutProduct = product;
        this.checkoutColour = colour;
        this.checkoutQuantity = quantity;

        attachListeners();
        loadBuyNowOrderSummary();
    }

    private void attachListeners() {

        view.getEsewaButton().addActionListener(
                e -> selectPayment("eSewa"));

        view.getKhaltiButton().addActionListener(
                e -> selectPayment("Khalti"));

        view.getCashOnDeliveryButton().addActionListener(
                e -> selectPayment("Cash on Delivery"));

        view.getCardButton().addActionListener(
                e -> selectPayment("Credit / Debit Card"));

        view.getPayButton().addActionListener(
                e -> confirmPayment());

        view.getCancelButton().addActionListener(
                e -> cancelPayment());

        view.getApplyCouponButton().addActionListener(
                e -> applyCoupon());
    }

    private void selectPayment(String method) {

        selectedMethod = method;

        view.getEsewaButton().setText("");
        view.getKhaltiButton().setText("");
        view.getCashOnDeliveryButton().setText("");
        view.getCardButton().setText("");

        switch (method) {

            case "eSewa":
                view.getEsewaButton().setText("✓");
                break;

            case "Khalti":
                view.getKhaltiButton().setText("✓");
                break;

            case "Cash on Delivery":
                view.getCashOnDeliveryButton().setText("✓");
                break;

            case "Credit / Debit Card":
                view.getCardButton().setText("✓");
                break;
        }
    }

    private void loadBuyNowOrderSummary() {

        if (checkoutProduct == null) {
            JOptionPane.showMessageDialog(
                    view, "No product selected.");
            return;
        }

        if (checkoutQuantity <= 0) {
            JOptionPane.showMessageDialog(
                    view, "Invalid product quantity.");
            return;
        }

        DefaultTableModel tableModel =
                new DefaultTableModel(
                        new String[]{"Product", "Amount"}, 0);

        double subtotal =
                checkoutProduct.getPrice() * checkoutQuantity;

        String productDetails =
                checkoutProduct.getProductName()
                + " | Colour: " + checkoutColour
                + " | Qty: " + checkoutQuantity;

        tableModel.addRow(new Object[]{
            productDetails,
            String.format("Rs. %.2f", subtotal)
        });

        view.getOrderTable().setModel(tableModel);

        updateTotal(subtotal);
    }

    private void loadCartOrderSummary() {

        User user = UserSession.getCurrentUser();

        if (user == null) {
            JOptionPane.showMessageDialog(
                    view,
                    "Please log in to view your cart.");
            return;
        }

        try {

            CartDAO cartDAO = new CartDAO();

            List<CartItem> items =
                    cartDAO.getCartItems(user.getId());

            DefaultTableModel tableModel =
                    new DefaultTableModel(
                            new String[]{"Product", "Amount"}, 0);

            double subtotal = 0;

            for (CartItem item : items) {

                double itemTotal = item.getSubtotal();

                subtotal += itemTotal;

                String productDetails =
                        item.getProduct().getProductName()
                        + " | Colour: " + item.getSelectedColour()
                        + " | Qty: " + item.getQuantity();

                tableModel.addRow(new Object[]{
                    productDetails,
                    String.format("Rs. %.2f", itemTotal)
                });
            }

            view.getOrderTable().setModel(tableModel);

            updateTotal(subtotal);

            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(
                        view, "Your cart is empty.");
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to load order summary: "
                    + e.getMessage());

            e.printStackTrace();
        }
    }

    private void updateTotal(double subtotal) {

        subtotalAmount = subtotal;
        appliedDiscount = 0;
        appliedCouponId = -1;
        appliedPromoCode = null;

        double delivery = 0;

        totalAmount = subtotalAmount + delivery;

        view.getSubtotalField().setText(
                String.format("Rs. %.2f", subtotalAmount));

        view.getDeliveryField().setText(
                String.format("Rs. %.2f", delivery));

        view.getDiscountField().setText(
                String.format("Rs. %.2f", appliedDiscount));

        view.getTotalField().setText(
                String.format("Rs. %.2f", totalAmount));
    }

    private void applyCoupon() {

        String promoCode =
                view.getPromoCodeField().getText().trim();

        if (promoCode.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view, "Please enter a promo code.");
            return;
        }

        Coupon coupon =
                couponDAO.getCouponByPromoCode(promoCode);

        if (coupon == null) {

            JOptionPane.showMessageDialog(
                    view, "Invalid promo code.");
            return;
        }

        if (!"Active".equalsIgnoreCase(coupon.getStatus())) {

            JOptionPane.showMessageDialog(
                    view, "This coupon is not active.");
            return;
        }

        if (coupon.getExpiryDate() == null
                || coupon.getExpiryDate().before(
                        java.sql.Date.valueOf(
                                java.time.LocalDate.now()))) {

            JOptionPane.showMessageDialog(
                    view, "This coupon has expired.");
            return;
        }

        if (subtotalAmount < coupon.getMinOrders()) {

            JOptionPane.showMessageDialog(
                    view,
                    "Minimum order amount is Rs. "
                    + coupon.getMinOrders());
            return;
        }

        double discount;

        if ("Percentage".equalsIgnoreCase(coupon.getType())) {

            discount =
                    subtotalAmount * coupon.getDiscount() / 100;

        } else if ("Fixed".equalsIgnoreCase(coupon.getType())) {

            discount = coupon.getDiscount();

        } else {

            JOptionPane.showMessageDialog(
                    view, "Invalid coupon discount type.");
            return;
        }

        if (discount <= 0) {

            JOptionPane.showMessageDialog(
                    view, "Invalid coupon discount.");
            return;
        }

        appliedDiscount =
                Math.min(discount, subtotalAmount);

        appliedCouponId = coupon.getId();
        appliedPromoCode = coupon.getPromoCode();

        double delivery = 0;

        totalAmount =
                subtotalAmount + delivery - appliedDiscount;

        view.getDiscountField().setText(
                String.format("Rs. %.2f", appliedDiscount));

        view.getTotalField().setText(
                String.format("Rs. %.2f", totalAmount));

        JOptionPane.showMessageDialog(
                view,
                "Coupon applied successfully!\n"
                + "Promo Code: " + appliedPromoCode + "\n"
                + "Discount: Rs. "
                + String.format("%.2f", appliedDiscount));
    }

    private void confirmPayment() {

        if (selectedMethod.isEmpty()) {

            JOptionPane.showMessageDialog(
                    view, "Please select a payment method.");
            return;
        }

        if (totalAmount <= 0) {

            JOptionPane.showMessageDialog(
                    view,
                    "Your order amount is invalid or your cart is empty.");
            return;
        }

        User user = UserSession.getCurrentUser();

        if (user == null) {

            JOptionPane.showMessageDialog(
                    view, "Please log in before placing an order.");
            return;
        }

        ShippingInfo shippingInfo = view.getShippingInfo();

        if (shippingInfo == null) {

            JOptionPane.showMessageDialog(
                    view, "Delivery information is missing.");
            return;
        }

        StringBuilder address = new StringBuilder();

        String[] addressParts = {
            shippingInfo.getCountry(),
            shippingInfo.getProvince(),
            shippingInfo.getDistrict(),
            shippingInfo.getCity(),
            shippingInfo.getLandmark()
        };

        for (String part : addressParts) {

            if (part != null && !part.trim().isEmpty()) {

                if (address.length() > 0) {
                    address.append(", ");
                }

                address.append(part.trim());
            }
        }

        StringBuilder productDetails = new StringBuilder();

        int totalQuantity = 0;
        List<CartItem> purchasedItems = new ArrayList<>();

        if (checkoutProduct != null) {

            productDetails.append(
                    checkoutProduct.getProductName())
                    .append(" | Colour: ")
                    .append(checkoutColour)
                    .append(" | Qty: ")
                    .append(checkoutQuantity);

            totalQuantity = checkoutQuantity;

            CartItem buyNowItem = new CartItem(
                    0,
                    user.getId(),
                    checkoutProduct,
                    checkoutColour,
                    checkoutQuantity
            );

            purchasedItems.add(buyNowItem);

        } else {

            try {

                CartDAO cartDAO = new CartDAO();

                List<CartItem> items =
                        cartDAO.getCartItems(user.getId());

                if (items == null || items.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            view, "Your cart is empty.");
                    return;
                }

                for (CartItem item : items) {

                    if (productDetails.length() > 0) {
                        productDetails.append("; ");
                    }

                    productDetails.append(
                            item.getProduct().getProductName())
                            .append(" | Colour: ")
                            .append(item.getSelectedColour())
                            .append(" | Qty: ")
                            .append(item.getQuantity());

                    totalQuantity += item.getQuantity();
                    purchasedItems.add(item);
                }

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        view,
                        "Unable to read cart: " + e.getMessage());
                return;
            }
        }

        RecentOrderModel order = new RecentOrderModel();

        order.setUserId(user.getId());
        order.setCustomerName(user.getFullName());
        order.setCustomerEmail(user.getEmail());
        order.setProductName(productDetails.toString());
        order.setQuantity(totalQuantity);
        order.setTotalAmount(totalAmount);
        order.setOrderStatus("Order Placed");
        order.setPaymentMethod(selectedMethod);
        order.setDeliveryAddress(address.toString());

        order.setPromoCode(appliedPromoCode);
        order.setDiscountAmount(appliedDiscount);

        int savedOrderId =
                orderDAO.saveOrderWithItems(order, purchasedItems);

        if (savedOrderId <= 0) {

            JOptionPane.showMessageDialog(
                    view,
                    "Unable to save your order. Please try again.");

            return;
        }

        if (appliedCouponId > 0) {

            boolean couponRecorded =
                    couponDAO.recordCouponUsage(
                            user.getId(),
                            appliedCouponId);

            if (!couponRecorded) {

                JOptionPane.showMessageDialog(
                        view,
                        "Your order was saved, but coupon usage "
                        + "could not be recorded. Please contact support.");
            }
        }

        String orderNumber = "ORD" + savedOrderId;

        String orderDate =
                new SimpleDateFormat("dd-MM-yyyy")
                        .format(new Date());

        String estimatedDelivery = "To be confirmed";

        ConfirmforUser confirmation = new ConfirmforUser(
                orderNumber,
                orderDate,
                selectedMethod,
                estimatedDelivery,
                address.toString(),
                totalAmount
        );

        confirmation.setLocationRelativeTo(null);
        confirmation.setVisible(true);

        view.dispose();
    }

    private void cancelPayment() {

        int choice = JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to cancel payment and return to Dashboard?",
                "Cancel Payment",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            view.dispose();

            Dashboardforuser dashboard =
                    new Dashboardforuser();

            dashboard.setLocationRelativeTo(null);
            dashboard.setVisible(true);
        }
    }
}