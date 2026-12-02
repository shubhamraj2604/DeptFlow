package com.example.DeptFlow.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter 
@Setter 
public class SignUpRequest {

    @NotBlank (message = "Name is Required")
    String name;

    @NotBlank (message = "UserName is Required")
    @Size(min = 3, max = 20, message = "Username must be 3-20 characters")
    String userName;

    @NotBlank (message = "email is required")
    @Email(message = "Enter a valid email")
    String email;

    @NotBlank (message = "password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    String passWord;
}
