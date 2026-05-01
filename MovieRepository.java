package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "booking_gen")
    @TableGenerator(name = "booking_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "booking_id", allocationSize = 1)
    private int bookingId;

    private int customerId;
    private int showId;
    private int numberOfSeats;
    private double totalAmount;
    private String bookingDate;
    private String bookingStatus;

    // seat numbers stored as comma-separated string e.g. "21,22,31"
    private String seatNumbers;

    public Booking() {}

    // Same constructor as original Booking
    public Booking(int customerId, int showId, int seats, double amount) {
        this.customerId = customerId;
        this.showId = showId;
        this.numberOfSeats = seats;
        this.totalAmount = amount;
        this.bookingDate = new java.util.Date().toString();
        this.bookingStatus = "Confirmed";
    }

    // Same cancelBooking logic as original
    public void cancelBooking() {
        this.bookingStatus = "Cancelled";
    }

    // Getters & Setters
    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getShowId() { return showId; }
    public void setShowId(int showId) { this.showId = showId; }

    public int getNumberOfSeats() { return numberOfSeats; }
    public void setNumberOfSeats(int numberOfSeats) { this.numberOfSeats = numberOfSeats; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public String getBookingDate() { return bookingDate; }
    public void setBookingDate(String bookingDate) { this.bookingDate = bookingDate; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    public String getSeatNumbers() { return seatNumbers; }
    public void setSeatNumbers(String seatNumbers) { this.seatNumbers = seatNumbers; }
}
