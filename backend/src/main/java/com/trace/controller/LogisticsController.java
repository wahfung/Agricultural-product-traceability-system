package com.trace.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.trace.dto.ApiResponse;
import com.trace.dto.LogisticsDTO;
import com.trace.entity.Logistics;
import com.trace.entity.User;
import com.trace.service.LogisticsService;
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
@RequestMapping("/api/logistics")
public class LogisticsController {

    private static final Logger log = LoggerFactory.getLogger(LogisticsController.class);

    private final LogisticsService logisticsService;
    private final UserService userService;

    public LogisticsController(LogisticsService logisticsService,
                               UserService userService) {
        this.logisticsService = logisticsService;
        this.userService = userService;
    }

    @GetMapping("/list")
    public ApiResponse<List<Logistics>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        try {
            User currentUser = getCurrentUser();
            IPage<Logistics> result;

            if ("ADMIN".equals(currentUser.getRole())) {
                result = logisticsService.findAll(page, size);
            } else {
                result = logisticsService.findByOperatorId(currentUser.getId(), page, size);
            }

            return ApiResponse.success(result.getRecords(), result.getTotal());
        } catch (Exception e) {
            log.error("Failed to fetch logistics: {}", e.getMessage());
            return ApiResponse.error("Failed to fetch logistics");
        }
    }

    @PostMapping
    public ApiResponse<Logistics> create(@RequestBody LogisticsDTO dto) {
        try {
            User currentUser = getCurrentUser();
            Logistics logistics = logisticsService.create(dto, currentUser.getId());
            return ApiResponse.success(logistics);
        } catch (Exception e) {
            log.error("Failed to create logistics: {}", e.getMessage());
            return ApiResponse.error("Failed to create logistics");
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable Long id) {
        try {
            logisticsService.deleteById(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            log.error("Failed to delete logistics: {}", e.getMessage());
            return ApiResponse.error("Failed to delete logistics");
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