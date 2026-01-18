package com.mainapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.mainapp.entity.User;
import com.mainapp.security.JwtUtil;
import com.mainapp.service.UserService;

import java.io.IOException;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public UserController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // GET PROFILE (used by frontend profile page)
    @GetMapping("/profile")
    public User getProfile(@RequestParam String email) {
        return userService.getUserByEmail(email);
    }

    // UPLOAD PROFILE IMAGE (manual users)
    @PostMapping("/upload-image")
    public User uploadImage(
            @RequestParam Long userId,
            @RequestParam MultipartFile image) throws IOException {

        return userService.uploadProfileImage(userId, image);
    }

    // DELETE OWN ACCOUNT (JWT REQUIRED)
    @DeleteMapping("/delete")
    public String deleteOwnAccount(@RequestHeader("Authorization") String authHeader) {

        String token = extractToken(authHeader);
        String email = jwtUtil.extractEmail(token);

        userService.deleteUserByEmail(email);

        return "User account deleted successfully";
    }

    // 🔹 FIX: This method was missing
    private String extractToken(String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("Invalid Authorization header");
        }

        return authHeader.substring(7); // remove "Bearer "
    }
}
