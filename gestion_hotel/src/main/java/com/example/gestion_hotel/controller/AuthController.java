package com.example.gestion_hotel.controller;

import com.example.gestion_hotel.entity.JwtAuthResponse;
import com.example.gestion_hotel.entity.LoginRequest;
import com.example.gestion_hotel.entity.Role;
import com.example.gestion_hotel.entity.User;
import com.example.gestion_hotel.security.CustomUserDetails;
import com.example.gestion_hotel.security.JwtTokenProvider;
import com.example.gestion_hotel.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager,
                         JwtTokenProvider tokenProvider,
                         UserService userService,
                         PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);
            String jwt = tokenProvider.generateToken(authentication);

            CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
            User user = userDetails.getUser();

            JwtAuthResponse response = new JwtAuthResponse(
                    jwt,
                    user.getId(),
                    user.getUsername(),
                    user.getRole().name()
            );

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User newUser) {
        try {
            User existing = userService.findByUsername(newUser.getUsername());
            if (existing != null) {
                return ResponseEntity.status(400).body("Username already exists");
            }

            // Set default role to CLIENT if not provided
            if (newUser.getRole() == null) {
                newUser.setRole(Role.CLIENT);
            }

            // Encode password before saving
            newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));

            User saved = userService.saveUser(newUser);
            return ResponseEntity.ok(saved);
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating user: " + e.getMessage());
        }
    }
}

