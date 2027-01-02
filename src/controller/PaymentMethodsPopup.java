
package controller;

import javax.swing.JButton;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class PaymentMethodsPopup {

    public static void showPaymentMethods(JButton button) {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title = new JMenuItem("Available Payment Methods");
        title.setEnabled(false);
        popup.add(title);

        popup.addSeparator();

        JMenuItem cash = new JMenuItem("Cash on Delivery (COD)");
        cash.setEnabled(false);
        popup.add(cash);

        JMenuItem esewa = new JMenuItem("eSewa");
        esewa.setEnabled(false);
        popup.add(esewa);

        JMenuItem khalti = new JMenuItem("Khalti");
        khalti.setEnabled(false);
        popup.add(khalti);

        JMenuItem card = new JMenuItem("Debit / Credit Card");
        card.setEnabled(false);
        popup.add(card);

        popup.show(button, 0, button.getHeight());
    }
}
