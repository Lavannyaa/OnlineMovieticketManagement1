package com.movieticket.model;

import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.TABLE, generator = "customer_gen")
    @TableGenerator(name = "customer_gen", table = "id_gen", pkColumnName = "gen_name",
                    valueColumnName = "gen_val", pkColumnValue = "customer_id", allocationSize = 1)
    private int userId;

    private String username;
    private String password;
    private String email;
    private String phoneNumber;
    private String address;
    private String userType;
    private boolean isActive;
    private String registrationDate;
    private String lastLoginDate;

    // Same fields as original Customer
    private double walletBalance;
    private int totalBookings;
    private String membershipType;
    private String favoriteGenre;
    private double loyaltyPoints;

    public Customer() {}

    // Same constructor as original Customer
    public Customer(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.userType = "Customer";
        this.isActive = true;
        this.walletBalance = 1000.00;
        this.totalBookings = 0;
        this.membershipType = "Regular";
        this.loyaltyPoints = 0;
        this.registrationDate = new java.util.Date().toString();
    }

    // Same makePayment logic as original Customer.makePayment()
    public boolean makePayment(double amount) {
        if (walletBalance >= amount) {
            walletBalance -= amount;
            loyaltyPoints += amount * 0.05;
            return true;
        }
        return false;
    }

    // Same addToWallet logic as original
    public void addToWallet(double amount) {
        walletBalance += amount;
    }

    // Same validateLogin as original
    public boolean validateLogin() {
        if (isActive) {
            updateLastLogin();
            return true;
        }
        return false;
    }

    public void updateLastLogin() {
        this.lastLoginDate = new java.util.Date().toString();
    }

    // Getters & Setters
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getUserType() { return userType; }
    public void setUserType(String userType) { this.userType = userType; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }

    public String getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(String registrationDate) { this.registrationDate = registrationDate; }

    public String getLastLoginDate() { return lastLoginDate; }
    public void setLastLoginDate(String lastLoginDate) { this.lastLoginDate = lastLoginDate; }

    public double getWalletBalance() { return walletBalance; }
    public void setWalletBalance(double walletBalance) { this.walletBalance = walletBalance; }

    public int getTotalBookings() { return totalBookings; }
    public void setTotalBookings(int totalBookings) { this.totalBookings = totalBookings; }

    public String getMembershipType() { return membershipType; }
    public void setMembershipType(String membershipType) { this.membershipType = membershipType; }

    public String getFavoriteGenre() { return favoriteGenre; }
    public void setFavoriteGenre(String favoriteGenre) { this.favoriteGenre = favoriteGenre; }

    public double getLoyaltyPoints() { return loyaltyPoints; }
    public void setLoyaltyPoints(double loyaltyPoints) { this.loyaltyPoints = loyaltyPoints; }
}
