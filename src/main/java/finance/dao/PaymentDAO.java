package finance.dao;

import finance.model.Payment;

import java.time.LocalDate;
import java.util.List;

public interface PaymentDAO {

    public void addPayment(int subscriptionId, Payment payment) throws SQLException;

    public Payment getPaymentById(int paymentId) throws SQLException;

    public List<Payment> getAllPaymentsBySubscriptionId(int subscriptionId) throws SQLException;

    public List<Payment> getAllPayments(int profileId) throws SQLException;

    public List<Payment> getAllPaymentsByRange(int profileId, LocalDate startDate, LocalDate endDate) throws SQLException;

}

