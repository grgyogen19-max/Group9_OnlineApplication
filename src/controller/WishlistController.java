
package controller;

import dao.WishlistDAO;
import model.Product;
import model.UserSession;
import view.Whislistforuserframe;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.io.File;
import java.util.List;

public class WishlistController {

    private final Whislistforuserframe view;
    private final WishlistDAO wishlistDAO;

    public WishlistController(Whislistforuserframe view) {
        this.view = view;
        this.wishlistDAO = new WishlistDAO();

        loadWishlist();
    }

    // Load customer's wishlist
    public void loadWishlist() {

        view.getWishlistItemsPanel().removeAll();

        if (UserSession.getCurrentUser() == null) {
            JOptionPane.showMessageDialog(
                    view, "Please login to view your Wishlist."
            );
            return;
        }

        int userId = UserSession.getCurrentUser().getId();

        List<Product> products =
                wishlistDAO.getWishlistProducts(userId);

        if (products.isEmpty()) {

            JLabel emptyLabel = new JLabel(
                    "Your Wishlist is empty."
            );

            emptyLabel.setFont(
                    new Font("Segoe UI", Font.BOLD, 20)
            );

            view.getWishlistItemsPanel().add(emptyLabel);

        } else {

            for (Product product : products) {
                createProductCard(product, userId);
            }
        }

        view.getWishlistItemsPanel().revalidate();
        view.getWishlistItemsPanel().repaint();
    }

    // Create one product card
    private void createProductCard(Product product, int userId) {

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(180, 250));
        card.setLayout(new BorderLayout(5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        new EmptyBorder(8, 8, 8, 8)
                )
        );

        // Product image
        JLabel imageLabel = new JLabel(
                "No image", SwingConstants.CENTER
        );

        imageLabel.setPreferredSize(new Dimension(160, 120));

        String imagePath = product.getImagePath();

        if (imagePath != null
                && !imagePath.trim().isEmpty()
                && new File(imagePath).exists()) {

            ImageIcon icon = new ImageIcon(imagePath);

            Image scaledImage = icon.getImage().getScaledInstance(
                    150, 120, Image.SCALE_SMOOTH
            );

            imageLabel.setText("");
            imageLabel.setIcon(new ImageIcon(scaledImage));
        }

        // Product information
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(Color.WHITE);

        JLabel nameLabel = new JLabel(product.getProductName());
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 13));

        JLabel categoryLabel = new JLabel(
                "Category: " + product.getCategory()
        );

        JLabel priceLabel = new JLabel(
                "Rs. " + product.getPrice()
        );

        infoPanel.add(nameLabel);
        infoPanel.add(categoryLabel);
        infoPanel.add(priceLabel);

        // Remove button
        JButton removeButton = new JButton("Remove");

        removeButton.addActionListener(e -> {

            int confirm = JOptionPane.showConfirmDialog(
                    view,
                    "Remove this product from your Wishlist?",
                    "Confirm Remove",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                boolean removed = wishlistDAO.removeFromWishlist(
                        userId, product.getId()
                );

                if (removed) {
                    JOptionPane.showMessageDialog(
                            view, "Product removed successfully."
                    );

                    loadWishlist();

                } else {
                    JOptionPane.showMessageDialog(
                            view, "Unable to remove product."
                    );
                }
            }
        });
        card.add(imageLabel, BorderLayout.NORTH);
card.add(infoPanel, BorderLayout.CENTER);
card.add(removeButton, BorderLayout.SOUTH);

// Make product card clickable
card.setCursor(new Cursor(Cursor.HAND_CURSOR));
imageLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
infoPanel.setCursor(new Cursor(Cursor.HAND_CURSOR));

// Open product details when customer clicks the product
card.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        openProductDetails(product);
    }
});

imageLabel.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        openProductDetails(product);
    }
});

infoPanel.addMouseListener(new MouseAdapter() {
    @Override
    public void mouseClicked(MouseEvent e) {
        openProductDetails(product);
    }
});

view.getWishlistItemsPanel().add(card);

        
    }
    private void openProductDetails(Product product) {

    view.ProductDetails details = new view.ProductDetails();

    details.setProduct(product);

    details.setLocationRelativeTo(null);
    details.setVisible(true);

    view.dispose();
}
}
