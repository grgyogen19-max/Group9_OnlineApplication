package model;

public class ProductDetailsModel {

    private int rating = 0;
    private int quantity = 1;
    private boolean wishlisted = false;

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        if (rating >= 0 && rating <= 5) {
            this.rating = rating;
        }
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity() {
        quantity++;
    }

    public void decreaseQuantity() {
        if (quantity > 1) {
            quantity--;
        }
    }

    public boolean isWishlisted() {
        return wishlisted;
    }

    public void toggleWishlist() {
        wishlisted = !wishlisted;
    }
}