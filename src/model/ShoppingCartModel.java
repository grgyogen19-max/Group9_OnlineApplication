package model;

public class ShoppingCartModel {

    private final int[] quantities = {1, 1, 1};
    private final double[] prices;
    private final double deliveryCharge;
    private double discountRate = 0;

    public ShoppingCartModel(double iphonePrice,
            double earbudsPrice, double watchPrice,
            double deliveryCharge) {

        prices = new double[]{
            iphonePrice, earbudsPrice, watchPrice
        };

        this.deliveryCharge = deliveryCharge;
    }

    public void increaseQuantity(int index) {
        quantities[index]++;
    }

    public void decreaseQuantity(int index) {
        if (quantities[index] > 1) {
            quantities[index]--;
        }
    }

    public void removeProduct(int index) {
        quantities[index] = 0;
    }

    public int getQuantity(int index) {
        return quantities[index];
    }

    public double getProductTotal(int index) {
        return prices[index] * quantities[index];
    }

    public double getSubtotal() {
        double subtotal = 0;

        for (int i = 0; i < prices.length; i++) {
            subtotal += getProductTotal(i);
        }

        return subtotal;
    }

    public double getDeliveryCharge() {
        return getSubtotal() > 0 ? deliveryCharge : 0;
    }

    public boolean applyCoupon(String code) {

        if (code.trim().equalsIgnoreCase("NEXA10")) {
            discountRate = 0.10;
            return true;
        }

        if (code.trim().equalsIgnoreCase("NEXA20")) {
            discountRate = 0.20;
            return true;
        }

        return false;
    }

    public double getDiscount() {
        return getSubtotal() * discountRate;
    }

    public double getTotal() {
        return getSubtotal() + getDeliveryCharge()
                - getDiscount();
    }
}