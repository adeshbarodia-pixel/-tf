package com.turf.management.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.turf.management.model.User;
import com.turf.management.service.UserService;

@Controller
@RequestMapping("/admin/user-management") // Adjust the request mapping accordingly
public class UserController { // Renamed from UserController

    @Autowired
    private UserService userService;

    // Display list of users
    @GetMapping
    public String listUsers(Model model) {
        List<User> users = userService.findAllUsers();
        model.addAttribute("users", users);
        return "user-list"; // Create user-list.html in templates
    }

    // Show form for adding/editing user
    @GetMapping("/new")
    public String showUserForm(Model model) {
        model.addAttribute("user", new User());
        return "user-form"; // Create user-form.html in templates
    }

    // Save user
    @PostMapping
    public String saveUser(@ModelAttribute User user) {
        userService.save(user);
        return "redirect:/admin/user-management"; // Redirect to user list after saving
    }

    // Delete user
    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/user-management"; // Redirect to user list after deleting
    }

    // Get user details by ID (optional)
    @GetMapping("/{id}")
    public String getUserById(@PathVariable Long id, Model model) {
        User user = userService.findUserById(id);
        if (user != null) {
            model.addAttribute("user", user);
            return "user-details"; // Create user-details.html in templates
        } else {
            return "error"; // Handle case where user is not found
        }
    }
}
