package com.example.DeptFlow.Service;

import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.DeptFlow.Models.Admin;
import com.example.DeptFlow.Repository.AdminRepository;
import com.example.DeptFlow.dto.SignUpRequest;

@Service 
public class AuthService {
    private final PasswordEncoder passwordEncoder;
    private final AdminRepository adminRepository;

    public AuthService(PasswordEncoder passwordEncoder , AdminRepository adminRepository) {
        this.passwordEncoder = passwordEncoder;
        this.adminRepository = adminRepository;
    }



    public String signUp(SignUpRequest signUpRequest) {
        // Implementation for signing up a new user

        if(adminRepository.existsByUserName(signUpRequest.getUserName())){
            throw new RuntimeException("Username exists");
        }


        if(adminRepository.existsByEmail(signUpRequest.getEmail())){
            throw new RuntimeException("Email already exist");
        }

        Admin admin = new Admin();
        admin.setName(signUpRequest.getName());
        admin.setPassword(passwordEncoder.encode(signUpRequest.getPassWord()));
        admin.setEmail(signUpRequest.getEmail());
        admin.setUserName(signUpRequest.getUserName());
        adminRepository.save(admin);
        return "Admin Registered Successfully";
    }


    public String login(String userName , String password){
        Optional<Admin> am = adminRepository.findByUserName(userName);
        if(am.isEmpty()){
            return "User not Found";
        }

        Admin admin = am.get();
        String pass = admin.getPassword();

        if(!passwordEncoder.matches(password , pass)){
            return "Invalid password or username";
        }
        
        return "Login Successful";
    }
}