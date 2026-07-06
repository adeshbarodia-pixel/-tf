package com.turf.management.controller;

import com.turf.management.model.TurfBooking;
import com.turf.management.repository.TurfBookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class AdminController {

    @Autowired
    private TurfBookingRepository bookingRepository;

    // Admin dashboard to view all bookings
    @PostMapping("/admin-dashboard")
    public String getAllBookings(Model model) {
        List<TurfBooking> bookings = bookingRepository.findAll();
        model.addAttribute("bookings", bookings);
        return "admin-dashboard"; // Thymeleaf template for the admin dashboard
    }

    // Accept the booking (set status to "ACCEPTED")
    @PostMapping("/admin/accept/{id}")
    public String acceptBooking(@PathVariable("id") Long id) {
        TurfBooking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null && booking.getStatus().equals("PENDING")) {
            booking.setStatus("ACCEPTED");
            bookingRepository.save(booking); // Save the updated booking status
        }
        return "redirect:/admin-dashboard"; // Redirect back to the admin dashboard
    }

    // Deny the booking (set status to "DENIED")
    @PostMapping("/admin/deny/{id}")
    public String denyBooking(@PathVariable("id") Long id) {
        TurfBooking booking = bookingRepository.findById(id).orElse(null);
        if (booking != null && booking.getStatus().equals("PENDING")) {
            booking.setStatus("DENIED");
            bookingRepository.save(booking); // Save the updated booking status
        }
        return "redirect:/admin-dashboard"; // Redirect back to the admin dashboard
    }
}
