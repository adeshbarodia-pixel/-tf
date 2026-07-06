package com.turf.management.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.turf.management.model.User;
import com.turf.management.repository.UserRepository;
import com.turf.management.service.UserService;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    // Display the login page
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Return the Thymeleaf template name
    }

    // Handle login form submission
    @PostMapping("/register")
    public String register(User user, Model model) {
        if (userService.isUsernameTaken(user.getUsername())) {
            model.addAttribute("error", "Username is already taken.");
            return "register"; // Return to the registration page
        }
        userService.save(user); // Save the new user
        return "redirect:/login"; // Redirect to login page after successful registration
    }

    @PostMapping("/login")
    public String login(@RequestParam("username") String username,
                        @RequestParam("password") String password, Model model) {
        Optional<User> user = userRepository.findByUsername(username);
        
        if (user.isPresent() && userService.checkPassword(user.get(), password)) {
            model.addAttribute("username", user.get().getUsername());
            return "redirect:/home"; // Redirect to the home page after successful login
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "login"; // Return to the login page if credentials are incorrect
        }
    }

    // Display the registration page
    @GetMapping("/register")
    public String showRegistrationPage() {
        return "register"; // Matches register.html in the templates folder
    }

    // Handle admin login
    @GetMapping("/admin-login")
    public String showLoginPage() {
        return "admin-login"; // return the admin login view (Thymeleaf template)
    }

    @PostMapping("/admin-login")
    public String handleLogin(@RequestParam("username") String username,
                              @RequestParam("password") String password,
                              Model model) {

        // Hardcoded admin credentials
        String defaultUsername = "adesh";
        String defaultPassword = "123";

        // Check if the entered credentials match the hardcoded ones
        if (username.equals(defaultUsername) && password.equals(defaultPassword)) {
            return "admin-bookings"; // redirect to the admin dashboard page
        } else {
            // Add error message to the model if credentials are invalid
            model.addAttribute("error", "Invalid username or password.");
            return "admin-login"; // return to the login page with error message
        }
    }
}
