package com.trace.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.trace.dto.ApiResponse;
import com.trace.entity.Logistics;
import com.trace.entity.Product;
import com.trace.entity.User;
import com.trace.service.LogisticsService;
import com.trace.service.ProductService;
import com.trace.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private static final Logger log = LoggerFactory.getLogger(AdminController.class);

    private final UserService userService;
    private final ProductService productService;
    private final LogisticsService logisticsService;

    public AdminController(UserService userService,
                           ProductService productService,
                           LogisticsService logisticsService) {
        this.userService = userService;
        this.productService = productService;
        this.logisticsService = logisticsService;
    }

    @GetMapping("/users")
    public ApiResponse<List<User>> users(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<User> result = userService.findAll(page, size);
            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch users: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch users");
        }
    }

    @DeleteMapping("/users/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteById(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            log.error("Failed to delete user: {}", e.getMessage());
            return ApiResponse.error("Failed to delete user");
        }
    }

    @GetMapping("/products")
    public ApiResponse<List<Product>> products(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<Product> result = productService.findAll(page, size);
            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch products: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch products");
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

    @GetMapping("/logistics")
    public ApiResponse<List<Logistics>> logistics(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            IPage<Logistics> result = logisticsService.findAll(page, size);
            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch logistics: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch logistics");
        }
    }

    @DeleteMapping("/logistics/{id}")
    public ApiResponse<Void> deleteLogistics(@PathVariable Long id) {
        try {
            logisticsService.deleteById(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            log.error("Failed to delete logistics: {}", e.getMessage());
            return ApiResponse.error("Failed to delete logistics");
        }
    }
}