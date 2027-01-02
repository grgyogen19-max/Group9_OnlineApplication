
package controller;

import dao.PaymentDAO;
import model.Payment;
import view.PaymentsADMIN;

import javax.swing.table.DefaultTableModel;
import java.util.List;

public class PaymentAdminController {

    private final PaymentsADMIN view;
    private final PaymentDAO paymentDAO;

    public PaymentAdminController(PaymentsADMIN view) {

        this.view = view;
        this.paymentDAO = new PaymentDAO();

        loadPayments();
    }

    public void loadPayments() {

        DefaultTableModel model =
                (DefaultTableModel) view.getPaymentsTable().getModel();

        model.setRowCount(0);

        List<Payment> payments = paymentDAO.getAllPayments();

        int sn = 1;

        for (Payment payment : payments) {

            model.addRow(new Object[]{
                sn++,
                payment.getOrderId(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getPaymentStatus(),
                payment.getPaymentDate()
            });
        }
    }
}
