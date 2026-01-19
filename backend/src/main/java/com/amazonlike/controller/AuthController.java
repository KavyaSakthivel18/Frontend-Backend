package com.amazonlike.controller;

import com.amazonlike.dto.AuthResponse;
import com.amazonlike.dto.LoginRequest;
import com.amazonlike.dto.UserDTO;
import com.amazonlike.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Authentication APIs for login and signup")
public class AuthController {
    
    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    @Operation(summary = "User Registration", description = "Register a new user account")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody UserDTO userDTO) {
        AuthResponse response = userService.register(userDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "User Login", description = "Authenticate user and get JWT token")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        AuthResponse response = userService.login(loginRequest);
        return ResponseEntity.ok(response);
    }
}
