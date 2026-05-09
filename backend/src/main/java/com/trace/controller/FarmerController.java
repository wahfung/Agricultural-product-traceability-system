package com.trace.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.trace.dto.ApiResponse;
import com.trace.dto.ProductDTO;
import com.trace.entity.Product;
import com.trace.entity.User;
import com.trace.service.ProductService;
import com.trace.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/farmer")
public class FarmerController {

    private static final Logger log = LoggerFactory.getLogger(FarmerController.class);

    private final ProductService productService;
    private final UserService userService;

    public FarmerController(ProductService productService,
                            UserService userService) {
        this.productService = productService;
        this.userService = userService;
    }

    @GetMapping("/products")
    public ApiResponse<List<Product>> products(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            User currentUser = getCurrentUser();
            IPage<Product> result;

            if ("ADMIN".equals(currentUser.getRole())) {
                result = productService.findAll(page, size);
            } else {
                result = productService.findByFarmerId(currentUser.getId(), page, size);
            }

            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch farmer products: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch products");
        }
    }

    @PostMapping("/products")
    public ApiResponse<Product> createProduct(@RequestBody ProductDTO dto) {
        try {
            User currentUser = getCurrentUser();
            Product product = productService.create(dto, currentUser.getId());
            return ApiResponse.success(product);
        } catch (Exception e) {
            log.error("Failed to create product: {}", e.getMessage());
            return ApiResponse.error("Failed to create product");
        }
    }

    @DeleteMapping("/products/{id}")
    public ApiResponse<Void> deleteProduct(@PathVariable Long id) {
        try {
            productService.deleteById(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            log.error("Failed to delete product: {}", e.getMessage());
            return ApiResponse.error("Failed to delete product");
        }
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        User user = userService.findByUsername(username);
        if (user == null) {
            throw new RuntimeException("Current user not found");
        }
        return user;
    }
}