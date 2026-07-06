package com.turf.management.controller;

import java.sql.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.turf.management.model.TurfBooking;
import com.turf.management.repository.TurfBookingRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class BookingController {

    @Autowired
    private TurfBookingRepository bookingRepository;

    // Manage all bookings
    @GetMapping("/manage-bookings")
    public String manageBookings(Model model) {
        List<TurfBooking> bookings = bookingRepository.findAll();
        model.addAttribute("bookings", bookings);
        return "manage-bookings"; // Renders the "manage-bookings.html" view
    }

    // View bookings for the logged-in user (Current and Past bookings)
    @GetMapping("/my-bookings")
    public String viewMyBookings(Model model) {
        List<TurfBooking> allBookings = bookingRepository.findAll();
        Date today = new Date(System.currentTimeMillis());

        List<TurfBooking> currentBookings = allBookings.stream()
                .filter(booking -> booking.getDate() != null && !booking.getDate().before(today))
                .collect(Collectors.toList());

        List<TurfBooking> pastBookings = allBookings.stream()
                .filter(booking -> booking.getDate() != null && booking.getDate().before(today))
                .collect(Collectors.toList());

        model.addAttribute("currentBooking", currentBookings);
        model.addAttribute("pastBooking", pastBookings);

        return "mybooking"; // Renders the "mybooking.html" view
    }

    // Cancel a booking by ID
    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable("id") Long id) {
        bookingRepository.deleteById(id);
        return "redirect:/my-bookings"; // Redirect to "my-booking" after cancellation
    }

    // View booking details by ID
    @GetMapping("/booking/{id}")
    public String getBookingById(@PathVariable Long id, Model model) {
        Optional<TurfBooking> booking = bookingRepository.findById(id);
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            return "booking-details"; // Renders the "booking-details.html" view
        } else {
            model.addAttribute("errorMessage", "Booking not found.");
            return "error"; // Renders an "error.html" view
        }
    }

    // Submit a new booking
    @PostMapping("/submit-booking")
    public String submitBooking(
            @RequestParam("sport") String sport,
            @RequestParam("date") String date,
            @RequestParam("timeSlot") String timeSlot,
            @RequestParam("participants") int participants,
            Model model) {

        // Validate inputs
        if (!isValidDateFormat(date)) {
            model.addAttribute("error", "Invalid date format. Use YYYY-MM-DD.");
            return "booking-form"; // Return to the booking form with error
        }

        int pricePerPerson = getPricePerPerson(sport);
        if (pricePerPerson == 0) {
            model.addAttribute("error", "Invalid sport selection.");
            return "booking-form"; // Return to the booking form with error
        }

        // Create and save the booking
        Date bookingDate = Date.valueOf(date); // Converts string to `Date`
        double totalPrice = pricePerPerson * participants;

        TurfBooking booking = new TurfBooking();
        booking.setSport(sport);
        booking.setDate(bookingDate);
        booking.setTimeSlot(timeSlot);
        booking.setParticipants(participants);
        booking.setTotalPrice(totalPrice);
        booking.setStatus("Pending");

        bookingRepository.save(booking);

        // Get the auto-generated bookingId after saving
        Long bookingId = booking.getId();

        // Redirect to the booking confirmation page, passing the bookingId
        return "redirect:/booking-confirmation?bookingId=" + bookingId;
    }

    // Show booking confirmation page
    @GetMapping("/booking-confirmation")
    public String showBookingConfirmation(@RequestParam("bookingId") Long bookingId, Model model) {
        Optional<TurfBooking> booking = bookingRepository.findById(bookingId);
        
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            return "booking-confirmation"; // Renders the "booking-confirmation.html" view
        } else {
            model.addAttribute("errorMessage", "Booking not found.");
            return "error"; // Renders an error page if booking not found
        }
    }

    // Helper method: Validate date format
    private boolean isValidDateFormat(String date) {
        String regex = "^\\d{4}-\\d{2}-\\d{2}$";
        return date.matches(regex);
    }

    // Helper method: Get price per person based on sport
    private int getPricePerPerson(String sport) {
        return switch (sport.toLowerCase()) {
            case "cricket" -> 250;
            case "soccer" -> 500;
            case "hockey" -> 300;
            default -> 0;
        };
    }

    // Contact Us page
    @GetMapping("/contact-us")
    public String contactPage() {
        return "contact-us"; // Renders the "contact-us.html" view
    }

    // Handle contact form submissions
    @PostMapping("/submit-contact")
    public String submitContact(
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("message") String message,
            Model model) {

        // Log contact details for processing
        System.out.println("Contact Details: Name=" + name + ", Email=" + email + ", Message=" + message);

        model.addAttribute("successMessage", "Thank you, " + name + "! We will get back to you soon.");
        return "contact-us"; // Reloads the contact page with a success message
    }

    // Logout functionality
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); // Invalidates the current session
        return "redirect:/"; // Redirects to the home page
    }
}
