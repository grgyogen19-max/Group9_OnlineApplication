/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */




package controller;

import view.LoadingPage;
import view.ProductFeatureNew;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Cursor;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoadingPageController {

    private LoadingPage view;

    public LoadingPageController(LoadingPage view) {

        this.view = view;

        // Four service panels
        addServiceAction(
            view.getDeliveryPanel(),
            "Free Delivery",
            "Enjoy free delivery on orders over $50!"
        );

        addServiceAction(
            view.getPaymentPanel(),
            "Secure Payments",
            "Your payments are 100% protected."
        );

        addServiceAction(
            view.getSupportPanel(),
            "24/7 Support",
            "Our support team is here to help you anytime."
        );

        addServiceAction(
            view.getReturnPanel(),
            "Easy Returns",
            "Enjoy our 30-day return policy."
        );

        // Category panels
        addCategoryAction(view.getElectronicsPanel(), "Electronics");
        addCategoryAction(view.getComputerPanel(), "Computers");
        addCategoryAction(view.getFashionPanel(), "Fashion");
        addCategoryAction(view.getHomePanel(), "Home");
        addCategoryAction(view.getSportsPanel(), "Sports");
        addCategoryAction(view.getBagPanel(), "Bags");

        // Shop Now
        view.getShopNowButton().addActionListener(e -> openProducts());

        // Homepage buttons
        view.getHomeButton().addActionListener(e ->
            showMessage("Welcome to NexaCart Home!")
        );

        view.getCategoriesButton().addActionListener(e ->
            showMessage("Explore our categories!")
        );

        view.getDealsButton().addActionListener(e ->
            showMessage("Check out our latest deals!")
        );

        view.getAboutButton().addActionListener(e ->
            showMessage("Welcome to NexaCart!")
        );

        view.getViewOffersButton().addActionListener(e ->
            showMessage("Explore our latest offers!")
        );

        view.getCheckOffersButton().addActionListener(e ->
            showMessage("Thank you for checking our offers!")
        );

        // Search
        view.getSearchField().addActionListener(e -> {

            String search = view.getSearchField().getText().trim();

            if (search.isEmpty() ||
                search.equalsIgnoreCase("search")) {

                showMessage("Please enter something to search.");

            } else {

                showMessage("You searched for: " + search);
            }
        });

        // Header buttons
        view.getNotificationButton().addActionListener(e ->
            showMessage("No new notifications.")
        );

        view.getAccountButton().addActionListener(e ->
            showMessage("Account section will be connected later.")
        );

        view.getCartButton().addActionListener(e ->
            showMessage("Cart section will be connected later.")
        );
    }

    // Service panel actions
    // Service panel actions
private void addServiceAction(
        JPanel panel,
        String title,
        String message
) {
    addClickToPanel(panel, message);
}

// Make the panel and its child components clickable
private void addClickToPanel(
        java.awt.Container container,
        String message
) {
    container.setCursor(new Cursor(Cursor.HAND_CURSOR));

    container.addMouseListener(new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            showMessage(message);
        }
    });

    for (java.awt.Component component : container.getComponents()) {
        if (component instanceof java.awt.Container) {
            addClickToPanel(
                (java.awt.Container) component,
                message
            );
        } else {
            component.setCursor(new Cursor(Cursor.HAND_CURSOR));

            component.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    showMessage(message);
                }
            });
        }
    }
}

// Category panel actions
private void addCategoryAction(
        JPanel panel,
        String category
) {
    addClickToPanel(
        panel,
        category + " category selected!"
    );
}


    // Open product page
    private void openProducts() {

        ProductFeatureNew productPage =
            new ProductFeatureNew();

        productPage.setLocationRelativeTo(view);
        productPage.setVisible(true);

        view.dispose();
    }

    // Display messages
    private void showMessage(String message) {

        JOptionPane.showMessageDialog(
            view,
            message,
            "NexaCart",
            JOptionPane.INFORMATION_MESSAGE
        );
    }
}

