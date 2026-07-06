package com.turf.management.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turf.management.model.TurfBooking;
import com.turf.management.service.TurfBookingService;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private TurfBookingService turfBookingService;

    @GetMapping
    public String showDashboard(Model model) {
        model.addAttribute("sports", turfBookingService.getAllSports());
        return "dashboard"; // Refers to dashboard.html in resources/templates
    }

    @GetMapping("/book")
    public String bookSport(@PathVariable("sport") TurfBooking sport, Model model) {
        turfBookingService.bookTurf(sport);
        return "redirect:/booking-form"; // Redirect to the My Booking page after booking
    }
}
