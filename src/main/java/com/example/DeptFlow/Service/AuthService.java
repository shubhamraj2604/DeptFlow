package com.example.DeptFlow.Service;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.DeptFlow.Models.Admin;
import com.example.DeptFlow.Repository.AdminRepository;
import com.example.DeptFlow.dto.AdminProfileResponse;
import com.example.DeptFlow.dto.AuthResponse;
import com.example.DeptFlow.dto.LoginRequest;
import com.example.DeptFlow.dto.SignUpRequest;

@Service
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AdminRepository adminRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            PasswordEncoder passwordEncoder,
            AdminRepository adminRepository,
            JwtService jwtService,
            AuthenticationManager authenticationManager) {
        this.passwordEncoder = passwordEncoder;
        this.adminRepository = adminRepository;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    public AuthResponse signUp(SignUpRequest signUpRequest) {
        if (adminRepository.existsByUserName(signUpRequest.getUserName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        if (adminRepository.existsByEmail(signUpRequest.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        Admin admin = new Admin();
        admin.setName(signUpRequest.getName());
        admin.setPassword(passwordEncoder.encode(signUpRequest.getPassWord()));
        admin.setEmail(signUpRequest.getEmail());
        admin.setUserName(signUpRequest.getUserName());
        Admin savedAdmin = adminRepository.save(admin);

        return buildAuthResponse(savedAdmin);
    }

    public AuthResponse login(LoginRequest loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUserName(),
                        loginRequest.getPassword()));

        Admin admin = adminRepository.findByUserName(loginRequest.getUserName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid username or password"));

        return buildAuthResponse(admin);
    }

    public AdminProfileResponse getCurrentAdmin(String userName) {
        Admin admin = adminRepository.findByUserName(userName)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        return toProfileResponse(admin);
    }

    private AuthResponse buildAuthResponse(Admin admin) {
        String token = jwtService.generateToken(admin.getUserName());
        return new AuthResponse(
                token,
                "Bearer",
                jwtService.getExpirationMs(),
                toProfileResponse(admin));
    }

    private AdminProfileResponse toProfileResponse(Admin admin) {
        return new AdminProfileResponse(
                admin.getId(),
                admin.getName(),
                admin.getUserName(),
                admin.getEmail());
    }
}
