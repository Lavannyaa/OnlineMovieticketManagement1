package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "payment_gen")
    @TableGenerator(name = "payment_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "payment_id", allocationSize = 1)
    private int paymentId;

    private int bookingId;
    private int customerId;
    private double amount;
    private String paymentMethod;   // Cash / Card / UPI / Wallet
    private String paymentStatus;   // Pending / Completed / Failed
    private String transactionId;
    private String paymentDate;

    public Payment() {}

    // Same constructor as original Payment
    public Payment(int bookingId, int customerId, double amount) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentStatus = "Pending";
        this.paymentDate = new java.util.Date().toString();
    }

    // Same processPayment logic as original Payment.processPayment()
    public boolean processPayment(Customer customer) {
        if (amount <= 0) {
            paymentStatus = "Failed";
            return false;
        }
        if (paymentMethod != null && paymentMethod.equalsIgnoreCase("Wallet")) {
            if (customer.makePayment(amount)) {
                paymentStatus = "Completed";
            } else {
                paymentStatus = "Failed";
                return false;
            }
        } else {
            // UPI / Card / Cash - simulate success same as original
            paymentStatus = "Completed";
        }
        transactionId = "TXN" + System.currentTimeMillis();
        return true;
    }

    // Getters & Setters
    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getPaymentDate() { return paymentDate; }
    public void setPaymentDate(String paymentDate) { this.paymentDate = paymentDate; }
}
