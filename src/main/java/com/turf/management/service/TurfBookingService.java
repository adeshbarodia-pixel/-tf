package com.turf.management.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.turf.management.model.TurfBooking;
import com.turf.management.repository.TurfBookingRepository;

@Service
public class TurfBookingService {

    @Autowired
    private TurfBookingRepository bookingRepository;

    // Create or save a new booking
    public TurfBooking createBooking(TurfBooking booking) {
        booking.setStatus("Pending"); // Set default status to "Pending"
        return bookingRepository.save(booking);
    }

    // Retrieve all bookings
    public List<TurfBooking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Retrieve a booking by ID
    public TurfBooking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + id));
    }

    // Delete a booking by ID
    public void deleteBooking(Long id) {
        TurfBooking booking = getBookingById(id);
        bookingRepository.delete(booking);
    }

    // Retrieve bookings for a specific user by email
    public List<TurfBooking> getUserBookings(String email) {
        return bookingRepository.findAllByUserEmail(email);
    }

    // Retrieve bookings by status (e.g., "Pending", "Confirmed")
    public List<TurfBooking> getBookingsByStatus(String status) {
        return bookingRepository.findAllByStatus(status);
    }

    // Retrieve all available sports
    public List<String> getAllSports() {
        return Arrays.asList("Soccer", "Cricket", "Hockey");
    }

    // Book a turf (alternative to createBooking, focusing on basic status setup)
    public TurfBooking bookTurf(TurfBooking booking) {
        booking.setStatus("Pending");
        return bookingRepository.save(booking);
    }

    // Update booking status (e.g., to "Confirmed" or "Cancelled")
    public void updateBookingStatus(Long bookingId, String status) {
        TurfBooking booking = getBookingById(bookingId);
        booking.setStatus(status);
        bookingRepository.save(booking);
    }

    // Retrieve bookings for a specific date
    public List<TurfBooking> getBookingsByDate(java.sql.Date date) {
        return bookingRepository.findAllByDate(date);
    }

    // Retrieve bookings for a specific date and time slot
    public List<TurfBooking> getBookingsByDateAndTimeSlot(java.sql.Date date, String timeSlot) {
        return bookingRepository.findAllByDateAndTimeSlot(date, timeSlot);
    }

    // Retrieve bookings for a specific sport
    public List<TurfBooking> getBookingsBySport(String sport) {
        return bookingRepository.findAllBySport(sport);
    }
}
