import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import finance.dao.PaymentDAO;
import finance.model.Payment;
import finance.model.PaymentMethod;
import finance.model.SubscriptionStatus;

public class PaymentDAOMySql extends AbstractDAO implements PaymentDAO {

    public PaymentDAOMySql() throws SQLException {
        super();
    }

    @Override
    public void addPayment(int profileId, Payment payment) throws SQLException {
        String sql = "INSERT INTO payment (amount, date, subscription_id) VALUES (?, ?, ?)";

        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setDouble(1, payment.getAmount());
            pst.setTimestamp(2, Timestamp.valueOf(payment.getDate()));
            pst.setInt(3, payment.getSubscriptionId());
            pst.executeUpdate();
        }
    }

    @Override
    public Payment getPaymentById(int paymentId) throws SQLException {
        String sql = "SELECT * FROM payment WHERE id = ?";

        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setInt(1, paymentId);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    double amount = rs.getDouble("amount");
                    Date date = rs.getDate("date");
                    int subscriptionId = rs.getInt("subscription_id");
                    return new Payment(paymentId, amount, date.toLocalDate(), subscriptionId);
                }
            }
        }
        return null;
    }

    @Override
    public List<Payment> getAllPaymentsBySubscriptionId(int subscriptionId) throws SQLException {
        String sql = "SELECT * FROM payment WHERE subscription_id = ?";

        List<Payment> payments = new ArrayList<>();

        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setInt(1, subscriptionId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    double amount = rs.getDouble("amount");
                    Date date = rs.getDate("date");
                    SubscriptionStatus status = SubscriptionStatus.valueOf(rs.getString("status"));
                    PaymentMethod method = PaymentMethod.valueOf(rs.getString("method"));
                    payments.add(new Payment(id, amount, date.toLocalDate(), method, status, subscriptionId));
                }
            }
        }
        return payments;
    }

    @Override
    public List<Payment> getAllPayments(int profileId) throws SQLException {
        String sql = """ 
                    SELECT p.* FROM payment p
                    JOIN subscription s ON p.subscription_id = s.id
                    WHERE s.profile_id = ?
                    """;
        List<Payment> payments = new ArrayList<>();

        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setInt(1, profileId);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    double amount = rs.getDouble("amount");
                    Date date = rs.getDate("date");
                    SubscriptionStatus status = SubscriptionStatus.valueOf(rs.getString("status"));
                    PaymentMethod method = PaymentMethod.valueOf(rs.getString("method"));
                    int subscriptionId = rs.getInt("subscription_id");
                    payments.add(new Payment(id, amount, date.toLocalDate(), method, status, subscriptionId));
                }
            }
        }
        return payments;
    }

    @Override
    public List<Payment> getAllPaymentsByRange(int profileId, String startDate, String endDate) throws SQLException {
        String sql = """ 
                    SELECT p.* FROM payment p
                    JOIN subscription s ON p.subscription_id = s.id
                    WHERE s.profile_id = ? AND p.date BETWEEN ? AND ?
                    """;

        List<Payment> payments = new ArrayList<>();

        try (PreparedStatement pst = connection.prepareStatement(sql)) {
            pst.setInt(1, profileId);
            pst.setString(2, startDate);
            pst.setString(3, endDate);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    double amount = rs.getDouble("amount");
                    Date date = rs.getDate("date");
                    SubscriptionStatus status = SubscriptionStatus.valueOf(rs.getString("status"));
                    PaymentMethod method = PaymentMethod.valueOf(rs.getString("method"));
                    int subscriptionId = rs.getInt("subscription_id");
                    payments.add(new Payment(id, amount, date.toLocalDate(), method, status, subscriptionId));
                }
            }
        }
        return payments;
    }

}
