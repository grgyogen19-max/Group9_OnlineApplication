
package controller;

public class ProductDetailsController {

    // Open Wishlist page
    public void openWishlist() {
        view.wishlist wishlistPage = new view.wishlist();
        wishlistPage.setLocationRelativeTo(null);
        wishlistPage.setVisible(true);
    }

    // Open Profile page
    public void openProfile() {
        view.UserprofileFrame profilePage =
                new view.UserprofileFrame();

        profilePage.setLocationRelativeTo(null);
        profilePage.setVisible(true);
    }

    // Open Shopping Cart page
    public void openCart() {
        view.Shoppingcart cartPage =
                new view.Shoppingcart();

        cartPage.setLocationRelativeTo(null);
        cartPage.setVisible(true);
    }

}

