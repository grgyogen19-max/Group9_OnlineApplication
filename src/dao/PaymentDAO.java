
package dao;

import database.DataConnection;
import model.Payment;
import java.sql.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    public List<Payment> getAllPayments() {

        List<Payment> payments = new ArrayList<>();

        String sql = "SELECT payment_id, order_id, customer_name, "
                + "payment_method, transaction_id, payment_status, "
                + "amount, payment_date "
                + "FROM payments ORDER BY payment_date DESC";

        try (Connection con = DataConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Payment payment = new Payment();

                payment.setPaymentId(rs.getInt("payment_id"));
                payment.setOrderId(rs.getInt("order_id"));
                payment.setCustomerName(rs.getString("customer_name"));
                payment.setPaymentMethod(rs.getString("payment_method"));
                payment.setTransactionId(rs.getString("transaction_id"));
                payment.setPaymentStatus(rs.getString("payment_status"));
                payment.setAmount(rs.getDouble("amount"));
                payment.setPaymentDate(rs.getTimestamp("payment_date"));

                payments.add(payment);
            }

        } catch (Exception e) {
            System.out.println("Error loading payments: " + e.getMessage());
        }

        return payments;
    }
    // GET TOTAL SALES FROM PAID PAYMENTS
public double getTotalSales() {

    String sql = "SELECT COALESCE(SUM(amount), 0) "
               + "FROM payments "
               + "WHERE UPPER(payment_status) = 'PAID'";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        if (rs.next()) {
            return rs.getDouble(1);
        }

    } catch (Exception e) {
        System.out.println("Error calculating total sales: "
                + e.getMessage());
    }

    return 0.0;
}
// GET SALES SEPARATELY FOR EACH PAID ORDER
public List<Payment> getSalesByOrder() {

    List<Payment> sales = new ArrayList<>();

    String sql = "SELECT order_id, SUM(amount) AS total_amount, "
            + "MAX(payment_date) AS payment_date "
            + "FROM payments "
            + "WHERE UPPER(payment_status) = 'PAID' "
            + "GROUP BY order_id "
            + "ORDER BY order_id ASC";

    try (Connection con = DataConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {

            Payment payment = new Payment();

            payment.setOrderId(rs.getInt("order_id"));
            payment.setAmount(rs.getDouble("total_amount"));
            payment.setPaymentDate(
                    rs.getTimestamp("payment_date"));

            sales.add(payment);
        }

    } catch (Exception e) {
        System.out.println("Error loading order sales: "
                + e.getMessage());
    }

    return sales;
}
}
