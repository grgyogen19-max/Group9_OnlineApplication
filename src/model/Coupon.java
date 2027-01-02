
package model;

import java.sql.Date;

public class Coupon {

    private int id;
    private String promoCode;
    private double discount;
    private String type;
    private double minOrders;
    private Date expiryDate;
    private String status;

    public Coupon() {
    }

    public Coupon(int id, String promoCode, double discount,
                  String type, double minOrders,
                  Date expiryDate, String status) {

        this.id = id;
        this.promoCode = promoCode;
        this.discount = discount;
        this.type = type;
        this.minOrders = minOrders;
        this.expiryDate = expiryDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public void setPromoCode(String promoCode) {
        this.promoCode = promoCode;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getMinOrders() {
        return minOrders;
    }

    public void setMinOrders(double minOrders) {
        this.minOrders = minOrders;
    }

    public Date getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Date expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
