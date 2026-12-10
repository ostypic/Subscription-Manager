package menu;

import finance.dao.PaymentDAO;
import finance.dao.SubscriptionDAO;
import finance.model.SubscriptionStatus;

import finance.model.Payment;
import finance.model.PaymentMethod;
import finance.model.Profile;
import finance.model.Subscription;
import finance.model.SubscriptionStatus;
import finance.model.PaymentStatus;

import finance.utilities.SubscriptionSelector;
import finance.utilities.TerminalUtils;
import finance.utilities.InputValidator;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class PaymentMenu {

    private PaymentDAO paymentDAO;
    private SubscriptionDAO subscriptionDAO;
    private Profile selectedProfile;
    private SubscriptionSelector subselector;
    private Scanner scanner;


    public PaymentMenu(Profile selectedProfile, PaymentDAO paymentDAO, SubscriptionDAO subscriptionDAO, Scanner scanner) {
        this.selectedProfile = selectedProfile;
        this.paymentDAO = paymentDAO;
        this.scanner = scanner;
        this.subselector = new SubscriptionSelector(subscriptionDAO, scanner);
    }

    private void processPayment(Payment payment) {
        if (payment.getStatus() != PaymentStatus.PAID) {
            return;
        }

        Subscription subscription = payment.getSubscription();
        
        if (subscription.getStatus() == SubscriptionStatus.PENDING) {
            subscription.setStartDate(payment.getPaidOn());
            subscription.setNextRenewalDate(subscription.calculateNextRenewalDate());
            subscription.setStatus(SubscriptionStatus.ACTIVE);

            subscriptionDAO.updateSubscription(subscription, selectedProfile.getId());
        }

    }

    private void addPayment() {
        Subscription subscription = subselector.selectSubscription();

        if (subscription == null) {
            return;
        }

        LocalDate paymentDate;

        System.out.println("Please enter the payment's amount: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();
        System.out.println("Please enter the payment's date (YYYY-MM-DD): ");
        String date = scanner.nextLine();
        PaymentMethod method = InputValidator.readEnum(scanner, PaymentMethod.class, "Enter a payment method (CREDIT_CARD / DEBIT_CARD / CASH / OTHER): ");
        PaymentStatus status = InputValidator.readEnum(scanner, PaymentStatus.class, "Enter your payment's status (PENDING / PAID / FAILED): ");

        try {
            paymentDate = LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format");
            return;
        }

        Payment payment = new Payment(amount, paymentDate, method, status, subscription);

        try {
            paymentDAO.addPayment(payment, subscription.getId());
            

        } catch (SQLException e) {
            System.out.print("Failed to add payment: " + e.getMessage());
            return;
        }

        processPayment(payment);
    }

    private void displayPayments(List<Payment> payments) {
            System.out.println("\n========== YOUR PAYMENTS ==========");
            System.out.println("Profile: " + selectedProfile.getName());
            
            if (payments.isEmpty()) {
                System.out.println("No payments found for this profile.");
            } 

            else {
                 for (int i = 0; i < payments.size(); i++) {
                    main.java.finance.model.Payment s = payments.get(i);

                    System.out.printf(             
                        "%d. %-12s | %.2f | %-12s | %s | %s%n",
                        i + 1,
                        s.getPaidOn(),
                        s.getAmount(),
                        s.getMethod(),
                        s.getStatus(),
                        s.getSubscription().getName()
                   );
                }
           }
    }

    private void viewAllPayments() {
        try {

        List<Payment> payments = paymentDAO.getAllPayments(selectedProfile.getId());
        displayPayments(payments);

        } catch (Exception e) {
            System.out.println("Error retrieving payments: " + e.getMessage());
        }
   }

   private void viewPaymentsBySubscription() {
    try {
        Subscription selectedsub = subselector.selectSubscription(subscriptionDAO, scanner);

        List<Payment> payments = paymentDAO.getAllPaymentsBySubscriptionId(selectedsub.getId());

        displayPayments(payments);
        } catch (Exception e) {
            System.out.println("Error retrieving payments: " + e.getMessage());
        }
   }

   private void viewPaymentsByRange() {
        System.out.print("Enter start date (YYYY-MM-DD): ");
        String startDateStr = scanner.nextLine();
        System.out.print("Enter end date (YYYY-MM-DD): ");
        String endDateStr = scanner.nextLine();
       try {

            LocalDate startDate = LocalDate.parse(startDateStr);
            LocalDate endDate = LocalDate.parse(endDateStr);
            List<Payment> payments = paymentDAO.getAllPaymentsByRange(selectedProfile.getId(), startDate, endDate);

            displayPayments(payments);

        } catch (Exception e) {
            System.out.println("Error retrieving payments: " + e.getMessage());
        }
   }


    public void showPaymentMenu() {
         while (true) {
            System.out.println("========== PAYMENT MANAGEMENT ==========");
            System.out.println("1. Add payment");
            System.out.println("2. View all payments");
            System.out.println("3. View payments by subscription");
            System.out.println("4. Search payments by date range");
            System.out.println("\n");
            System.out.println("0. Return");
            System.out.println("\n");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    TerminalUtilities.clearScreen();
                    addPayment();
                    TerminalUtilities.pause(scanner);         
                    break;
                case 2:
                    TerminalUtilities.clearScreen();
                    viewAllPayments();
                    TerminalUtilities.pause(scanner);                 
                    break;
                case 3:
                    TerminalUtilities.clearScreen();
                    viewPaymentsBySubscription();
                    TerminalUtilities.pause(scanner);             
                    break;
                case 4:
                    TerminalUtilities.clearScreen();
                    viewPaymentsByRange(); 
                    TerminalUtilities.pause(scanner);                 
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Please enter a valid option");
            }


    }
  }
}
