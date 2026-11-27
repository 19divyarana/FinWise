package com.finwise.server.controller;

import org.springframework.web.bind.annotation.*;
import com.finwise.server.dto.AuthResponse;
import com.finwise.server.dto.LoginRequest;
import com.finwise.server.dto.SignupRequest;
import com.finwise.server.service.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService service;

    public AuthController(AuthService service) { this.service = service; }

    @PostMapping("/signup")
    public AuthResponse signup(@Valid @RequestBody SignupRequest r) {
        return service.signup(r);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest r) {
        return service.login(r);
    }
}