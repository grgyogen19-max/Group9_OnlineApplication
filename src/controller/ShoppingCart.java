
package controller;

import javax.swing.*;

public class ShoppingCart{

    private int iphoneQty = 1;
    private int earbudsQty = 1;
    private int watchQty = 1;

    private final int iphonePrice = 799;
    private final int earbudsPrice = 129;
    private final int watchPrice = 249;

    private final JLabel iphoneQuantity;
    private final JLabel earbudsQuantity;
    private final JLabel watchQuantity;

    private final JLabel iphoneTotal;
    private final JLabel earbudsTotal;
    private final JLabel watchTotal;

    private final JLabel subtotal;
    private final JLabel total;

    public ShoppingCart(
            JLabel iq, JLabel eq, JLabel wq,
            JLabel ip, JLabel ep, JLabel wp,
            JLabel sub, JLabel grandTotal) {

        iphoneQuantity = iq;
        earbudsQuantity = eq;
        watchQuantity = wq;

        iphoneTotal = ip;
        earbudsTotal = ep;
        watchTotal = wp;

        subtotal = sub;
        total = grandTotal;

        updateCart();
    }

    public void updateCart() {

        iphoneQuantity.setText("" + iphoneQty);
        earbudsQuantity.setText("" + earbudsQty);
        watchQuantity.setText("" + watchQty);

        iphoneTotal.setText("$" + (iphonePrice * iphoneQty));
        earbudsTotal.setText("$" + (earbudsPrice * earbudsQty));
        watchTotal.setText("$" + (watchPrice * watchQty));

        int sum = (iphonePrice * iphoneQty)
                + (earbudsPrice * earbudsQty)
                + (watchPrice * watchQty);

        subtotal.setText("$" + sum);
        total.setText("$" + sum);
    }

    public void increaseIphone() {
        iphoneQty++;
        updateCart();
    }

    public void decreaseIphone() {
        if (iphoneQty > 1) {
            iphoneQty--;
            updateCart();
        }
    }

    public void increaseEarbuds() {
        earbudsQty++;
        updateCart();
    }

    public void decreaseEarbuds() {
        if (earbudsQty > 1) {
            earbudsQty--;
            updateCart();
        }
    }

    public void increaseWatch() {
        watchQty++;
        updateCart();
    }

    public void decreaseWatch() {
        if (watchQty > 1) {
            watchQty--;
            updateCart();
        }
    }
}

