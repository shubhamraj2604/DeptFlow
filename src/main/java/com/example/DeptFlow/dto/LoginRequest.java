package com.example.DeptFlow.dto;

import com.fasterxml.jackson.annotation.JsonAlias;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "Username is required")
    @JsonAlias("username")
    private String userName;

    @NotBlank(message = "Password is required")
    @JsonAlias("passWord")
    private String password;
}
