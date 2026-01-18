package com.mainapp.service;

import java.io.File;
import java.io.IOException;
import java.util.Collections;
import java.util.Optional;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;

import com.mainapp.dto.LoginRequest;
import com.mainapp.dto.RegisterRequest;
import com.mainapp.entity.User;
import com.mainapp.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private static final String GOOGLE_CLIENT_ID =
            "462152208992-rr72bh6r312e9vslkr2d0db27rv6hubc.apps.googleusercontent.com";

    // ✅ Correct JSON factory
    private static final JsonFactory JSON_FACTORY = GsonFactory.getDefaultInstance();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // ================= MANUAL REGISTER =================
    public User registerUser(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setAuthProvider("MANUAL");

        return userRepository.save(user);
    }

    // ================= MANUAL LOGIN =================
    public User loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }

    // ================= GOOGLE SIGNUP / SIGNIN =================
    public User googleSignUpOrSignIn(String idTokenString) {

        GoogleIdToken.Payload payload = verifyGoogleToken(idTokenString);

        String email = payload.getEmail();
        String googleId = payload.getSubject();
        String name = (String) payload.get("name");
        String picture = (String) payload.get("picture");

        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            return existing.get();
        }

        User user = new User();
        user.setEmail(email);
        user.setGoogleId(googleId);
        user.setName(name);
        user.setProfileImage(picture);
        user.setAuthProvider("GOOGLE");

        return userRepository.save(user);
    }

    // ================= GOOGLE TOKEN VERIFICATION =================
    private GoogleIdToken.Payload verifyGoogleToken(String idTokenString) {

        try {
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(
                    new NetHttpTransport(),
                    JSON_FACTORY)
                    .setAudience(Collections.singletonList(GOOGLE_CLIENT_ID))
                    .build();

            GoogleIdToken idToken = verifier.verify(idTokenString);

            if (idToken == null) {
                throw new RuntimeException("Invalid Google token");
            }

            return idToken.getPayload();

        } catch (Exception e) {
            throw new RuntimeException("Google authentication failed");
        }
    }

    // ================= PROFILE =================
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ================= IMAGE UPLOAD =================
    public User uploadProfileImage(Long userId, MultipartFile image) throws IOException {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String uploadDir = "uploads/";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        String filePath = uploadDir + image.getOriginalFilename();
        image.transferTo(new File(filePath));

        user.setProfileImage(filePath);
        return userRepository.save(user);
    }

    // ================= DELETE OWN USER =================
    public void deleteUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        userRepository.delete(user);
    }
}
