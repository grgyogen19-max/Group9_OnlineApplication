package model;

import java.util.ArrayList;
import java.util.List;

public class AdminDashboardModel {

    private int totalUsers;
    private int totalProducts;
    private int totalOrders;
    private double totalSales;
    private List<Payment> salesByOrder;

    public AdminDashboardModel() {
        salesByOrder = new ArrayList<>();
    }

    public int getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(int totalUsers) {
        this.totalUsers = totalUsers;
    }

    public int getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(int totalProducts) {
        this.totalProducts = totalProducts;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(int totalOrders) {
        this.totalOrders = totalOrders;
    }

    public double getTotalSales() {
        return totalSales;
    }

    public void setTotalSales(double totalSales) {
        this.totalSales = totalSales;
    }

    public List<Payment> getSalesByOrder() {
        return salesByOrder;
    }

    public void setSalesByOrder(List<Payment> salesByOrder) {
        this.salesByOrder = salesByOrder == null
                ? new ArrayList<>()
                : new ArrayList<>(salesByOrder);
    }
}