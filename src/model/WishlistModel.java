package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WishlistModel {

    private List<Product> products;

    public WishlistModel() {
        products = new ArrayList<>();
    }

    public WishlistModel(List<Product> products) {
        setProducts(products);
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void setProducts(List<Product> products) {
        this.products = products == null
                ? new ArrayList<>()
                : new ArrayList<>(products);
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }

    public int getProductCount() {
        return products.size();
    }

    public boolean containsProduct(int productId) {
        for (Product product : products) {
            if (product.getId() == productId) {
                return true;
            }
        }

        return false;
    }
}