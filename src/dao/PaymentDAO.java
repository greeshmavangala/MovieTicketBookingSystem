package dao;

import java.util.HashMap;

import dto.Payment;

public class PaymentDAO {

    private static HashMap<Integer, Payment> payments = new HashMap<>();

    // Add Payment
    public void addPayment(Payment payment) {
        payments.put(payment.getPaymentId(), payment);
    }

    // Get Payment
    public Payment getPayment(int paymentId) {
        return payments.get(paymentId);
    }

    // Remove Payment
    public void removePayment(int paymentId) {
        payments.remove(paymentId);
    }

    // Get All Payments
    public HashMap<Integer, Payment> getAllPayments() {
        return payments;
    }

    // Check Payment Exists
    public boolean paymentExists(int paymentId) {
        return payments.containsKey(paymentId);
    }
}