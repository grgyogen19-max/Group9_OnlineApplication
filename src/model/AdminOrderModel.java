package model;

public class AdminOrderModel {

    private String orderId;
    private String customer;
    private double amount;
    private String status;
    private String date;

    public AdminOrderModel(String orderId,
            String customer, double amount,
            String status, String date) {

        this.orderId = orderId;
        this.customer = customer;
        this.amount = amount;
        this.status = status;
        this.date = date;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomer() {
        return customer;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    public String getDate() {
        return date;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
