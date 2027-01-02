/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package controller;

import view.DashboradForUserFrame;
import javax.swing.JOptionPane;
import javax.swing.JButton;
import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DashboradForUserController {

    private DashboradForUserFrame view;

    public DashboradForUserController(DashboradForUserFrame view) {

        this.view = view;

        // Dashboard cards
        makeClickable(view.getPanelCategory(), "Categories");
        makeClickable(view.getPanelMyorder(), "My Order");
        makeClickable(view.getWishlistPanel(), "WishList");
        makeClickable(view.getCuponPanel(), "Coupon");

        // Wishlist heart buttons
        view.getBtnWishlist1().addActionListener(e ->
                toggleHeart(view.getBtnWishlist1()));

        view.getBtnWishlist2().addActionListener(e ->
                toggleHeart(view.getBtnWishlist2()));

        view.getBtnWishlist3().addActionListener(e ->
                toggleHeart(view.getBtnWishlist3()));

        // Header buttons
        view.getNotificationButton().addActionListener(e ->
                showMessage("Notifications"));

        view.getCartButton().addActionListener(e ->
                showMessage("My Cart"));

        view.getAccountButton().addActionListener(e ->
                showMessage("My Account"));

        // Make header buttons look clickable
        styleHeaderButton(view.getNotificationButton());
        styleHeaderButton(view.getCartButton());
        styleHeaderButton(view.getAccountButton());
    }

    // Display popup message
    private void showMessage(String message) {
        JOptionPane.showMessageDialog(
                view,
                message + " clicked!"
        );
    }

    // Make dashboard panels clickable
    private void makeClickable(Component component, String message) {

        component.setCursor(new Cursor(Cursor.HAND_CURSOR));

        component.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showMessage(message);
            }
        });

        if (component instanceof Container) {
            for (Component child :
                    ((Container) component).getComponents()) {
                makeClickable(child, message);
            }
        }
    }

    // Toggle wishlist heart
    private void toggleHeart(JButton button) {

        if (button.getText().equals("♡")) {

            button.setText("♥");
            button.setForeground(Color.RED);

        } else {

            button.setText("♡");
            button.setForeground(new Color(235, 135, 110));
        }
    }

    // Style header buttons
    private void styleHeaderButton(JButton button) {

        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }
}
