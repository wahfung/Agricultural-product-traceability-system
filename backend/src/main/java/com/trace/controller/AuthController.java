package com.trace.controller;

import com.trace.dto.ApiResponse;
import com.trace.dto.LoginRequest;
import com.trace.dto.RegisterRequest;
import com.trace.entity.User;
import com.trace.security.JwtTokenProvider;
import com.trace.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    private final UserService userService;
    private final JwtTokenProvider jwtTokenProvider;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthController(UserService userService,
                          JwtTokenProvider jwtTokenProvider,
                          BCryptPasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.jwtTokenProvider = jwtTokenProvider;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ApiResponse<Map<String, Object>> login(@RequestBody LoginRequest request) {
        try {
            User user = userService.findByUsername(request.getUsername());
            if (user == null) {
                return ApiResponse.error("User not found");
            }

            if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return ApiResponse.error("Invalid password");
            }

            String token = jwtTokenProvider.generateToken(
                    user.getUsername(), user.getRole(), user.getId());

            Map<String, Object> data = new HashMap<>();
            data.put("token", token);
            data.put("id", user.getId());
            data.put("username", user.getUsername());
            data.put("role", user.getRole());
            data.put("nickname", user.getNickname());

            return ApiResponse.success(data);
        } catch (Exception e) {
            log.error("Login failed: {}", e.getMessage());
            return ApiResponse.error("Login failed");
        }
    }

    @PostMapping("/register")
    public ApiResponse<User> register(@RequestBody RegisterRequest request) {
        try {
            if (request.getRole() == null || request.getRole().isEmpty()) {
                request.setRole("USER");
            }
            User user = userService.register(request);
            return ApiResponse.success(user);
        } catch (Exception e) {
            log.error("Registration failed: {}", e.getMessage());
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/info")
    public ApiResponse<User> info() {
        try {
            String username = SecurityContextHolder.getContext()
                    .getAuthentication().getName();
            User user = userService.findByUsername(username);
            if (user == null) {
                return ApiResponse.error("User not found");
            }
            return ApiResponse.success(user);
        } catch (Exception e) {
            log.error("Failed to get user info: {}", e.getMessage());
            return ApiResponse.error("Failed to get user info");
        }
    }
}