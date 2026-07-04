package service;

import dao.PaymentDAO;
import dto.Payment;
import dto.PaymentMethod;
import dto.PaymentStatus;

public class PaymentService {

    private PaymentDAO paymentDAO = new PaymentDAO();

    // Card Payment
    public boolean cardPayment(Payment payment) {

        payment.setPaymentMethod(PaymentMethod.CARD);
        payment.setPaymentStatus(PaymentStatus.SUCCESS);

        paymentDAO.addPayment(payment);

        return true;
    }

    // UPI Payment
    public boolean upiPayment(Payment payment) {

        payment.setPaymentMethod(PaymentMethod.UPI);
        payment.setPaymentStatus(PaymentStatus.SUCCESS);

        paymentDAO.addPayment(payment);

        return true;
    }

    // Wallet Payment
    public boolean walletPayment(Payment payment) {

        payment.setPaymentMethod(PaymentMethod.WALLET);
        payment.setPaymentStatus(PaymentStatus.SUCCESS);

        paymentDAO.addPayment(payment);

        return true;
    }

    // View Payment
    public Payment viewPayment(int paymentId) {
        return paymentDAO.getPayment(paymentId);
    }

}