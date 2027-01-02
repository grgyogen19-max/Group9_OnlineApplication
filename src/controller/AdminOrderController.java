package controller;

import model.AdminOrderModel;
import view.adminseeorder;
import java.util.ArrayList;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

public class AdminOrderController {

    private final adminseeorder view;
    private final ArrayList<AdminOrderModel> orders;
    private DefaultTableModel tableModel;

    public AdminOrderController(adminseeorder view) {
        this.view = view;
        this.orders = new ArrayList<>();

        loadOrders();
        setupTable();
        setupFilter();
        setupSearch();
        setupAction();
        setupNavigation();
        displayOrders();
    }
    private void setupNavigation() {

    view.Dashboardbutton.addActionListener(e -> {
        new view.AdminFeature().setVisible(true);
        view.dispose();
    });

    view.productbutton.addActionListener(e -> {
        new view.AdminProduct().setVisible(true);
        view.dispose();
    });

    view.Settingsbutton1.addActionListener(e -> {
        new view.adminsettings().setVisible(true);
        view.dispose();
    });

    view.Accountbutton.addActionListener(e -> {
        new view.adminaccount().setVisible(true);
        view.dispose();
    });

    view.Logoutbutton.addActionListener(e -> {
        int choice = javax.swing.JOptionPane.showConfirmDialog(
                view,
                "Are you sure you want to logout?",
                "Logout",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (choice == javax.swing.JOptionPane.YES_OPTION) {
            new view.LoginFram().setVisible(true);
            view.dispose();
        }
    });

view.paymentbutton.addActionListener(e -> {
    new view.PaymentsforUser().setVisible(true);
    view.dispose();
});

view.Couponsbutton.addActionListener(e -> {
    new view.Couponsforuser_Activebutton().setVisible(true);
    view.dispose();
});
view.Userbutton.addActionListener(e -> {
    new view.AdminFeature().setVisible(true);
    view.dispose();
});
    }
private void setupAction() {
    view.Ordertable.addMouseListener(
            new java.awt.event.MouseAdapter() {

        @Override
        public void mouseClicked(java.awt.event.MouseEvent e) {

            int row = view.Ordertable.rowAtPoint(e.getPoint());
            int column = view.Ordertable.columnAtPoint(e.getPoint());

            if (row >= 0 && column == 6) {

                String orderId = view.Ordertable
                        .getValueAt(row, 1).toString();

                for (AdminOrderModel order : orders) {

                    if (order.getOrderId().equals(orderId)) {

                        JOptionPane.showMessageDialog(view,
                                "Order ID: " + order.getOrderId()
                                + "\nCustomer: " + order.getCustomer()
                                + "\nAmount: $" + order.getAmount()
                                + "\nStatus: " + order.getStatus()
                                + "\nDate: " + order.getDate(),
                                "Order Details",
                                JOptionPane.INFORMATION_MESSAGE);

                        break;
                    }
                }
            }
        }
    });
}
    private void loadOrders() {

        orders.add(new AdminOrderModel(
                "#12345", "Ram Kumar", 899,
                "Delivered", "2026-10-15"));

        orders.add(new AdminOrderModel(
                "#12340", "Amit Mahato", 499,
                "Pending", "2026-10-13"));

        orders.add(new AdminOrderModel(
                "#10005", "Hem Sah", 399,
                "Processing", "2026-10-12"));

        orders.add(new AdminOrderModel(
                "#10345", "Sita Kumari", 799,
                "Canceled", "2026-10-11"));
    }

    private void setupTable() {

        String[] columns = {
            "S.N.", "Order ID", "Customer",
            "Amount", "Status", "Date", "Action"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        view.Ordertable.setModel(tableModel);
        view.Ordertable.setRowHeight(45);
        view.Ordertable.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        view.Ordertable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        view.Ordertable.getTableHeader().setBackground(
                new Color(157, 181, 215));

        view.Ordertable.setShowGrid(false);
        view.Ordertable.getTableHeader()
                .setReorderingAllowed(false);

        view.Ordertable.getColumnModel().getColumn(4)
                .setCellRenderer(new DefaultTableCellRenderer() {

            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value,
                    boolean isSelected, boolean hasFocus,
                    int row, int column) {

                super.getTableCellRendererComponent(
                        table, value, isSelected,
                        hasFocus, row, column);

                setHorizontalAlignment(SwingConstants.CENTER);
                setForeground(Color.BLACK);
                setOpaque(true);

                String status = String.valueOf(value);

                switch (status) {
                    case "Delivered":
                        setBackground(new Color(166, 225, 128));
                        break;

                    case "Pending":
                        setBackground(new Color(235, 207, 184));
                        break;

                    case "Processing":
                        setBackground(new Color(125, 174, 219));
                        break;

                    case "Canceled":
                        setBackground(new Color(210, 163, 163));
                        break;

                    default:
                        setBackground(Color.WHITE);
                }

                return this;
            }
        });
    }

    private void setupFilter() {

        view.allstatusComboBox.removeAllItems();

        view.allstatusComboBox.addItem("All Status");
        view.allstatusComboBox.addItem("Delivered");
        view.allstatusComboBox.addItem("Pending");
        view.allstatusComboBox.addItem("Processing");
        view.allstatusComboBox.addItem("Canceled");

        view.allstatusComboBox.addActionListener(
                e -> displayOrders());
    }

    private void setupSearch() {

        view.searchorders.setText("");

        view.searchorders.getDocument()
                .addDocumentListener(new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                displayOrders();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                displayOrders();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                displayOrders();
            }
        });
    }

    private void displayOrders() {

        tableModel.setRowCount(0);

        String search = view.searchorders.getText()
                .trim().toLowerCase();

        String selectedStatus = String.valueOf(
                view.allstatusComboBox.getSelectedItem());

        int sn = 1;

        for (AdminOrderModel order : orders) {

            boolean matchesSearch =
                    order.getOrderId().toLowerCase().contains(search)
                    || order.getCustomer().toLowerCase().contains(search);

            boolean matchesStatus =
                    selectedStatus.equals("All Status")
                    || order.getStatus().equals(selectedStatus);

            if (matchesSearch && matchesStatus) {

                tableModel.addRow(new Object[]{
                    sn++,
                    order.getOrderId(),
                    order.getCustomer(),
                    "$" + String.format("%.0f", order.getAmount()),
                    order.getStatus(),
                    order.getDate(),
                    "View"
                });
            }
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            adminseeorder view = new adminseeorder();

            new AdminOrderController(view);

            view.setLocationRelativeTo(null);
            view.setVisible(true);
        });
    }
}
