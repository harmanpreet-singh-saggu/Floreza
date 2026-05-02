package com.example.Shopify.demo.RequestModel;

import jakarta.validation.constraints.NotBlank;

public class ChangeProfile {
    
    @NotBlank(message = "New Password is mandatory !")
    private String firstname;
    
    @NotBlank(message = "Confirm New Password is mandatory !")
    private String lastname;
}
