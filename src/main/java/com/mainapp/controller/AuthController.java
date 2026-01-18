package com.mainapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.mainapp.dto.GoogleTokenRequest;
import com.mainapp.dto.LoginRequest;
import com.mainapp.dto.RegisterRequest;
import com.mainapp.entity.User;
import com.mainapp.security.JwtUtil;
import com.mainapp.service.UserService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // MANUAL REGISTER
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        User user = userService.registerUser(request);
        String token = jwtUtil.generateToken(user.getEmail());

        Map<String, Object> res = new HashMap<>();
        res.put("token", token);
        res.put("user", user);

        return ResponseEntity.ok(res);
    }

    // MANUAL LOGIN
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        User user = userService.loginUser(request);
        String token = jwtUtil.generateToken(user.getEmail());

        Map<String, Object> res = new HashMap<>();
        res.put("token", token);
        res.put("user", user);

        return ResponseEntity.ok(res);
    }

    // GOOGLE SIGNUP / SIGNIN
    @PostMapping("/google")
    public ResponseEntity<?> google(@RequestBody GoogleTokenRequest request) {

        User user = userService.googleSignUpOrSignIn(request.getIdToken());
        String token = jwtUtil.generateToken(user.getEmail());

        Map<String, Object> res = new HashMap<>();
        res.put("token", token);
        res.put("user", user);

        return ResponseEntity.ok(res);
    }
}
