package controller;

import model.ShoppingCartModel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import java.text.DecimalFormat;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.Font;
import java.awt.Insets;
import java.awt.Color;

public class PaymentController {

    public PaymentController(
            ShoppingCartModel model,
            JTable table,
            JTextField subtotal,
            JTextField delivery,
            JTextField discount,
            JTextField total) {

        DecimalFormat format =
                new DecimalFormat("#,##0.00");

        String[] products = {
            "Apple iPhone 15",
            "Wireless Earbuds",
            "Smart Watch"
        };

        DefaultTableModel tableModel =
                new DefaultTableModel(
                    new String[]{"Product", "Qty", "Price"}, 0
                ) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };

        for (int i = 0; i < products.length; i++) {

            if (model.getQuantity(i) > 0) {

                tableModel.addRow(new Object[]{
                    products[i],
                    model.getQuantity(i),
                    "$" + format.format(model.getProductTotal(i))
                });
            }
        }

        table.setModel(tableModel);

        subtotal.setText(
            "$" + format.format(model.getSubtotal()));

        delivery.setText(
            model.getDeliveryCharge() == 0
            ? "Free"
            : "$" + format.format(model.getDeliveryCharge()));

        discount.setText(
            "$" + format.format(model.getDiscount()));

        total.setText(
            "$" + format.format(model.getTotal()));

        subtotal.setEditable(false);
        delivery.setEditable(false);
        discount.setEditable(false);
        total.setEditable(false);
    }
private String selectedPayment = "";

public void setupPaymentButtons(
        JButton esewa, JButton khalti,
        JButton card, JButton cash,
        JButton confirm,
        JPanel esewaPanel, JPanel khaltiPanel,
        JPanel cardPanel, JPanel cashPanel) {

    JButton[] buttons = {esewa, khalti, card, cash};

    JPanel[] panels = {
        esewaPanel, khaltiPanel, cardPanel, cashPanel
    };

    String[] methods = {
        "eSewa", "Khalti",
        "Credit / Debit Card", "Cash on Delivery"
    };

    for (int i = 0; i < buttons.length; i++) {

        final int index = i;

        buttons[i].addActionListener(e -> {
System.out.println("Payment button clicked");

            selectedPayment = methods[index];

            for (int j = 0; j < buttons.length; j++) {

buttons[j].setText(j == index ? "\u2713" : "");
buttons[j].setFont(new Font("Dialog", Font.BOLD, 18));
buttons[j].setForeground(new Color(0, 128, 0));
buttons[j].setMargin(new Insets(0, 0, 0, 0));
                panels[j].setBackground(
                    j == index
                    ? new Color(220, 240, 255)
                    : Color.WHITE
                );
            }
        });
    }
confirm.setText("Confirm Payment");
    confirm.addActionListener(e -> confirmPayment());
}

private void confirmPayment() {

    if (selectedPayment.isEmpty()) {

        JOptionPane.showMessageDialog(null,
            "Please select a payment method.");

        return;
    }

    JOptionPane.showMessageDialog(null,
        "Demo order confirmed!\nPayment Method: "
        + selectedPayment
        + "\nNo real payment processed.");
}
}
