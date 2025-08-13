package com.student.clubportal.controller;

import com.student.clubportal.dto.LoginRequest;
import com.student.clubportal.dto.LoginResponse;
import com.student.clubportal.service.AuthServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthServices authService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
        LoginResponse resp = authService.login(request);
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        // If token stateless, front-end just drops token. Optionally maintain blacklist.
        return ResponseEntity.ok().build();
    }
    
    // Temporary endpoint to test password encoding
    @GetMapping("/test-password/{password}")
    public ResponseEntity<String> testPassword(@PathVariable String password) {
        String encoded = passwordEncoder.encode(password);
        return ResponseEntity.ok("Original: " + password + ", Encoded: " + encoded);
    }
    
    // Simple test endpoint to verify backend is working
    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("Backend is working! Server time: " + java.time.LocalDateTime.now());
    }
}
