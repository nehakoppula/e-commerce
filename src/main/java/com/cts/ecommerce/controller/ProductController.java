package com.cts.ecommerce.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cts.ecommerce.dto.ProductRequest;
import com.cts.ecommerce.dto.ProductResponse;
import com.cts.ecommerce.mapper.ProductMapper;
import com.cts.ecommerce.model.Product;
import com.cts.ecommerce.repository.ProductRepository;

import java.util.List;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductController(ProductRepository productRepository, ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    // ==================== REST API ====================

    // ✅ Get all products (API)
    @GetMapping("/api")
    @ResponseBody
    public List<ProductResponse> listAllApi() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toDto)
                .toList();
    }

    // ✅ Get product by ID (API)
    @GetMapping("/api/{id}")
    @ResponseBody
    public ProductResponse getByIdApi(@PathVariable Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        return productMapper.toDto(product);
    }

    // ✅ Create new product ( ADMIN ) (API)
    
    @PostMapping("/api/admin")
    @ResponseBody
    public ProductResponse createApi(@Valid @RequestBody ProductRequest dto) {
        Product product = productMapper.toEntity(dto);
        return productMapper.toDto(productRepository.save(product));
    }

    // ✅ Update product (Admin) (API)
    @PutMapping("/api/admin/{id}")
    @ResponseBody
    public ProductResponse updateApi(@PathVariable Long id, @Valid @RequestBody ProductRequest dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        productMapper.updateEntity(dto, product);
        return productMapper.toDto(productRepository.save(product));
    }

    // ✅ Delete product (Admin) (API)
    @DeleteMapping("/api/admin/{id}")
    @ResponseBody
    public void deleteApi(@PathVariable Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Product not found with id " + id);
        }
        productRepository.deleteById(id);
    }

    // ==================== Thymeleaf Pages ====================

    // Products / Shop page
    @GetMapping
    public String productsPage(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "products"; // maps to products.html Thymeleaf template
    }

    // Product detail page
    @GetMapping("/{id}")
    public String productDetailPage(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id " + id));
        model.addAttribute("product", product);
        return "product-detail"; // maps to product-detail.html Thymeleaf template
    }
}
