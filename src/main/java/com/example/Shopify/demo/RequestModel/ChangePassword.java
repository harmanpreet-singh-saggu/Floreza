package com.example.Shopify.demo.RequestModel;

import jakarta.validation.constraints.NotBlank;

public class ChangePassword {
    
    @NotBlank(message = "New Password is mandatory !")
    private String newpassword;
    
    @NotBlank(message = "Confirm New Password is mandatory !")
    private String confirmnewpassword;

    public ChangePassword(String newpassword, String confirmnewpassword) {
        this.newpassword = newpassword;
        this.confirmnewpassword = confirmnewpassword;
    }

    public ChangePassword() {
    }

    public String getNewpassword() {
        return newpassword;
    }

    public void setNewpassword(String newpassword) {
        this.newpassword = newpassword;
    }

    public String getConfirmnewpassword() {
        return confirmnewpassword;
    }

    public void setConfirmnewpassword(String confirmnewpassword) {
        this.confirmnewpassword = confirmnewpassword;
    }
    
    
}
