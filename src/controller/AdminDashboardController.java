package controller;

import dao.OrderDAO;
import dao.PaymentDAO;
import dao.ProductDAO;
import dao.UserDAO;
import model.AdminDashboardModel;
import model.Payment;
import view.Dashboardforadmin;
import view.OrderSalesChart;

import java.awt.BorderLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.Timer;

public class AdminDashboardController {

    private final Dashboardforadmin view;
    private final AdminDashboardModel model;

    private final UserDAO userDAO;
    private final ProductDAO productDAO;
    private final OrderDAO orderDAO;
    private final PaymentDAO paymentDAO;

    private final OrderSalesChart salesChart;
    private final Timer refreshTimer;

    public AdminDashboardController(Dashboardforadmin view) {

        this.view = view;

        this.model = new AdminDashboardModel();

        this.userDAO = new UserDAO();
        this.productDAO = new ProductDAO();
        this.orderDAO = new OrderDAO();
        this.paymentDAO = new PaymentDAO();

        this.salesChart = new OrderSalesChart();

        view.getDashboardButton().addActionListener(e -> {
            view.setVisible(true);
            view.toFront();
        });

        view.getOverallSalesChartPanel().setLayout(
                new BorderLayout()
        );

        view.getOverallSalesChartPanel().add(
                salesChart,
                BorderLayout.CENTER
        );

        view.getOverallSalesChartPanel().revalidate();
        view.getOverallSalesChartPanel().repaint();

        loadDashboardData();
        loadSalesChart();

        refreshTimer = new Timer(10000, e -> {
            loadDashboardData();
            loadSalesChart();
        });

        refreshTimer.start();

        view.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosed(WindowEvent e) {
                refreshTimer.stop();
            }
        });
    }

    private void loadDashboardData() {

        model.setTotalUsers(userDAO.getTotalUsers());

        model.setTotalProducts(productDAO.getTotalProducts());

        model.setTotalOrders(orderDAO.getTotalOrders());

        model.setTotalSales(paymentDAO.getTotalSales());

        view.getTotalUsersLabel().setText(
                String.valueOf(model.getTotalUsers())
        );

        view.getTotalProductsLabel().setText(
                String.valueOf(model.getTotalProducts())
        );

        view.getTotalOrdersLabel().setText(
                String.valueOf(model.getTotalOrders())
        );

        view.getTotalSalesLabel().setText(
                String.format("Rs. %.2f", model.getTotalSales())
        );
    }

    private void loadSalesChart() {

        List<Payment> sales = paymentDAO.getSalesByOrder();

        model.setSalesByOrder(sales);

        salesChart.setSales(model.getSalesByOrder());
    }
}