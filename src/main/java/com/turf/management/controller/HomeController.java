package com.turf.management.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.turf.management.model.TurfBooking;

@Controller
public class HomeController {

    // Display the dashboard page
    @GetMapping("/")
    public String homePage() {
        return "dashboard"; // Return the name of the Thymeleaf template for the dashboard
    }
    @GetMapping("/home")
    public String home() {
        return "home"; 
    }
    // Display the About Us page
    @GetMapping("/about-us") // Path for About Us page
    public String aboutUs() {
        return "aboutus"; // Return the name of the Thymeleaf template for About Us
    }
        @GetMapping("/book-turf")
        public String getBookingForm() {
            return "booking-form";
        }

        // POST for form submissions
        @PostMapping("/book")
        public String submitBooking(@ModelAttribute TurfBooking booking) {
            // handle booking logic
            return "booking-success";
        
    }

    // Handle turf booking submission
    @PostMapping("/home-book-turf")
    public String bookTurf(@RequestParam("turf") String turf,
                           @RequestParam("date") String date,
                           @RequestParam("time") String time,
                           Model model) {
        // Logic to save the booking to the database
        // For example, call a booking service to save the booking
        // bookingService.bookTurf(turf, date, time);

        // You can add success message to the model if necessary
        model.addAttribute("successMessage", "Booking for " + turf + " on " + date + " at " + time + " was successful.");

        return "redirect:/dashboard"; // After booking, redirect to the dashboard or another page
   
    }
}
