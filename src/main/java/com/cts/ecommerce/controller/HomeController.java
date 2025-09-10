package com.cts.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cts.ecommerce.model.Product;
import com.cts.ecommerce.repository.ProductRepository;

import java.security.Principal;

@Controller
public class HomeController {

    private final ProductRepository productRepository;

    public HomeController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Landing page accessible by everyone
    @GetMapping("/")
    public String landingPage(Model model, Principal principal) {
        // If a user is logged in, add their username to the model
        if (principal != null) {
            model.addAttribute("username", principal.getName());
        }
        return "landing"; // maps to landing.html
    }
}
