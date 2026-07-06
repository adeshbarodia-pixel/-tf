package com.turf.management.model;

import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "turf_bookings") // Custom table name
public class TurfBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Primary key

    @Column(nullable = false) // Mark as required
    private String sport;

    @Column(nullable = false) // Ensure date is required
    private Date date;

    @Column(nullable = false)
    private String timeSlot;

    @Column(nullable = false)
    private int participants;

    @Column(nullable = false)
    private double totalPrice;

    @Column(nullable = false)
    private String status = "Pending"; // Default status for new bookings

    // Optional fields
    private String location;
    private String userEmail;
    private int userId;

    // Default constructor
    public TurfBooking() {
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSport() {
        return sport;
    }

    public void setSport(String sport) {
        this.sport = sport;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public int getParticipants() {
        return participants;
    }

    public void setParticipants(int participants) {
        this.participants = participants;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Override toString for easier debugging
    @Override
    public String toString() {
        return "TurfBooking{" +
                "id=" + id +
                ", sport='" + sport + '\'' +
                ", date=" + date +
                ", timeSlot='" + timeSlot + '\'' +
                ", participants=" + participants +
                ", totalPrice=" + totalPrice +
                ", status='" + status + '\'' +
                ", location='" + location + '\'' +
                ", userEmail='" + userEmail + '\'' +
                ", userId=" + userId +
                '}';
    }
}
