package com.turf.management.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.turf.management.model.TurfBooking;

@Repository
public interface TurfBookingRepository extends JpaRepository<TurfBooking, Long> {

    // Find a booking by its ID and the user's email
    Optional<TurfBooking> findByIdAndUserEmail(Long id, String email);

    // Find bookings by their status
    List<TurfBooking> findAllByStatus(String status);

    // Find all bookings for a specific user by email
    List<TurfBooking> findAllByUserEmail(String email);

    // Find bookings for a specific user by email and status
    List<TurfBooking> findAllByUserEmailAndStatus(String email, String status);

    // Find all bookings for a specific date
    List<TurfBooking> findAllByDate(java.sql.Date date);

    // Find all bookings for a specific date and time slot
    List<TurfBooking> findAllByDateAndTimeSlot(java.sql.Date date, String timeSlot);

    // Find all bookings for a specific sport
    List<TurfBooking> findAllBySport(String sport);
}
