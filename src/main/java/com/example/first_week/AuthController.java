package com.example.first_week;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public Result<String> register(@Valid @RequestBody AuthRequest req) {
        return Result.ok(authService.register(req));
    }

    @PostMapping("/login")
    public Result<String> login(@Valid @RequestBody AuthRequest req) {
        return Result.ok(authService.login(req));
    }
}
