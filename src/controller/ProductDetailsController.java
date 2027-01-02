package controller;

import model.ProductDetailsModel;
import view.ProductDetails;
import javax.swing.JButton;
import javax.swing.Icon;
import java.awt.Color;

public class ProductDetailsController {

    private final ProductDetailsModel model;
    private final ProductDetails view;

    private final Icon filledStar;
    private final Icon emptyStar;

    public ProductDetailsController(
            ProductDetailsModel model,
            ProductDetails view) {

        this.model = model;
        this.view = view;

        JButton[] stars = view.getStarButtons();

        filledStar = stars[0].getIcon();
        emptyStar = stars[4].getIcon();

        for (int i = 0; i < stars.length; i++) {

            final int rating = i + 1;

            stars[i].addActionListener(e -> {
                model.setRating(rating);
                updateStars();
            });
        }

        updateStars();
    }

    private void updateStars() {

        JButton[] stars = view.getStarButtons();

        for (int i = 0; i < stars.length; i++) {

            stars[i].setText("");

            stars[i].setIcon(
                i < model.getRating()
                    ? filledStar : emptyStar
            );
        }
    }
}
