package com.chatbot.ai_chatbot.controller;
import com.chatbot.ai_chatbot.dto.AuthResponse;
import com.chatbot.ai_chatbot.dto.LoginRequest;
import com.chatbot.ai_chatbot.dto.RegisterRequest;
import com.chatbot.ai_chatbot.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}