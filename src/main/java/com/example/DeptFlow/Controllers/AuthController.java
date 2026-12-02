package com.example.DeptFlow.Controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.DeptFlow.Service.AuthService;
import com.example.DeptFlow.dto.SignUpRequest;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;

@RequestMapping("/api/auth")
@RestController 
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@Valid @RequestParam SignUpRequest request) {
        String admin = authService.signUp(request);
        return ResponseEntity.ok(admin);
    }
    
    @GetMapping("/login")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    
}
