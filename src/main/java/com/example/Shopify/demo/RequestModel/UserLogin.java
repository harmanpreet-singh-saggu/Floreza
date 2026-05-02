package com.example.Shopify.demo.RequestModel;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserLogin {
    
    @Email(regexp = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$", message = "Must be a well-formed email address")
    @NotBlank(message = "Email is mandatory !")
    @Column(unique=true)
    private String email;
    
    @NotBlank(message = "Name is mandatory !")
    private String name;
    
    @NotBlank(message = "Password is mandatory !")
    private String password;

    public UserLogin(String email, String password,String name) {
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public UserLogin() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
}
