
package controller;

import javax.swing.JButton;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JMenuItem;
import javax.swing.JPopupMenu;

public class NotificationPopup {

    // Default notification settings
    private static boolean orderUpdates = true;
    private static boolean deliveryUpdates = true;
    private static boolean offersPromotions = true;

    // NOTIFICATION BELL POPUP
    public static void showNotifications(JButton button) {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title = new JMenuItem("Notifications");
        title.setEnabled(false);
        popup.add(title);

        popup.addSeparator();

        JMenuItem message =
                new JMenuItem("No new notifications yet.");

        message.setEnabled(false);
        popup.add(message);

        popup.show(button, 0, button.getHeight());
    }

    // NOTIFICATION SETTINGS POPUP
    public static void showNotificationSettings(JButton button) {

        JPopupMenu popup = new JPopupMenu();

        JMenuItem title =
                new JMenuItem("Notification Settings");

        title.setEnabled(false);
        popup.add(title);

        popup.addSeparator();

        // Order Updates
        JCheckBoxMenuItem order =
                new JCheckBoxMenuItem("Order Updates", orderUpdates);

        order.addActionListener(e ->
                orderUpdates = order.isSelected()
        );

        popup.add(order);

        // Delivery Updates
        JCheckBoxMenuItem delivery =
                new JCheckBoxMenuItem("Delivery Updates", deliveryUpdates);

        delivery.addActionListener(e ->
                deliveryUpdates = delivery.isSelected()
        );

        popup.add(delivery);

        // Offers and Promotions
        JCheckBoxMenuItem offers =
                new JCheckBoxMenuItem("Offers and Promotions",
                        offersPromotions);

        offers.addActionListener(e ->
                offersPromotions = offers.isSelected()
        );

        popup.add(offers);

        popup.show(button, 0, button.getHeight());
    }

    // GETTERS FOR NOTIFICATION STATUS
    public static boolean isOrderUpdatesEnabled() {
        return orderUpdates;
    }

    public static boolean isDeliveryUpdatesEnabled() {
        return deliveryUpdates;
    }

    public static boolean isOffersPromotionsEnabled() {
        return offersPromotions;
    }
}
