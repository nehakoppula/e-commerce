package com.cts.ecommerce.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.cts.ecommerce.model.Product;
import com.cts.ecommerce.model.User;
import com.cts.ecommerce.repository.ProductRepository;
import com.cts.ecommerce.repository.UserRepository;
import com.cts.ecommerce.service.ImageProcessingService;
import com.cts.ecommerce.service.OrderService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
@PreAuthorize("hasAuthority('ROLE_ADMIN')")
public class AdminController {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderService orderService;
    private final ImageProcessingService imageProcessingService;
    
    // Directory to store uploaded images
    private static final String UPLOAD_DIR = "src/main/resources/static/images/products/";

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("products", productRepository.findAll());
        // For summary counts, orders are loaded in the page list view
        return "admin/dashboard";
    }

    @GetMapping("/orders")
    public String orders(Model model) {
        // For admin, list all users' orders - a simple approach is to expose via service + repo; to keep simple, reuse repo directly via service method returning all not implemented. For now, show empty list placeholder; detailed listing could be added later.
        return "admin/orders";
    }

    // Simple product CRUD pages
    @GetMapping("/products")
    public String products(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("product", new Product());
        return "admin/products";
    }

    @PostMapping("/products")
    public String createProduct(@ModelAttribute Product product, @RequestParam("imageFile") MultipartFile imageFile) {
        try {
            // Handle image upload
            if (!imageFile.isEmpty()) {
                String imageUrl = saveImage(imageFile);
                product.setImageUrl(imageUrl);
            } else {
                // Set empty image URL if no image is uploaded - will be handled by CSS
                product.setImageUrl("");
            }
            
            // Set default stock if not provided
            if (product.getStock() == null) {
                product.setStock(0);
            }
            
            productRepository.save(product);
        } catch (IOException e) {
            e.printStackTrace();
            // Handle error - you might want to add error handling here
        }
        return "redirect:/admin/products";
    }

    @PostMapping("/products/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute Product product, @RequestParam(value = "imageFile", required = false) MultipartFile imageFile) {
        try {
            product.setId(id);
            
            // Handle image upload if new image is provided
            if (imageFile != null && !imageFile.isEmpty()) {
                String imageUrl = saveImage(imageFile);
                product.setImageUrl(imageUrl);
            } else {
                // Keep existing image if no new image is uploaded
                Product existingProduct = productRepository.findById(id).orElse(null);
                if (existingProduct != null && existingProduct.getImageUrl() != null) {
                    product.setImageUrl(existingProduct.getImageUrl());
                } else {
                    product.setImageUrl("");
                }
            }
            
            // Set default stock if not provided
            if (product.getStock() == null) {
                product.setStock(0);
            }
            
            productRepository.save(product);
        } catch (IOException e) {
            e.printStackTrace();
            // Handle error - you might want to add error handling here
        }
        return "redirect:/admin/products";
    }

    @PostMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return "redirect:/admin/products";
    }

    // Users list (simple read-only or minimal update)
    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "admin/users";
    }
    
    // Helper method to save uploaded image with processing
    private String saveImage(MultipartFile imageFile) throws IOException {
        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_DIR);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        
        // Generate unique filename
        String originalFilename = imageFile.getOriginalFilename();
        String fileExtension = imageProcessingService.getFileExtension(originalFilename);
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
        
        // Process the image to standard dimensions
        byte[] processedImageBytes = imageProcessingService.processProductCardImage(imageFile);
        
        // Save processed image
        Path filePath = uploadPath.resolve(uniqueFilename);
        Files.write(filePath, processedImageBytes);
        
        // Return the URL path for the image (Spring Boot serves static resources from /static automatically)
        return "/images/products/" + uniqueFilename;
    }
}


