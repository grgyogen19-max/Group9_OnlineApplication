package model;

public class Product {

    private int productId;
    private String productName;
    private double price;
    private String imagePath;

    public Product(int productId, String productName,
                   double price, String imagePath) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.imagePath = imagePath;
    }

    public int getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public String getImagePath() {
        return imagePath;
    }
}