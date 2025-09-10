package com.cts.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.cts.ecommerce.model.User;
import com.cts.ecommerce.repository.UserRepository;

@Controller
public class LoginController {

    private final UserRepository userRepository;

    // Constructor injection for UserRepository
    public LoginController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Display register page with empty User object for Thymeleaf form binding
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User()); // Required for th:object="${user}"
        return "register"; // Thymeleaf template name: register.html
    }

    // Handle registration form submission
    @PostMapping(value = "/register", consumes = "application/x-www-form-urlencoded")
    public String registerUser(@ModelAttribute User user, Model model) {
        // Save user to MySQL
        userRepository.save(user);
        model.addAttribute("message", "User registered successfully!");
        return "login"; // Redirect or show login page after registration
    }

    // Display login page
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        return "login"; // Thymeleaf template name: login.html
    }
}
