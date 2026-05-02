package com.example.Shopify.demo.RequestModel;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRegister {
    
    @Email(regexp = "^[a-zA-Z0-9+_.-]+@[a-zA-Z0-9.-]+$", message = "Must be a well-formed email address")
    @NotBlank(message = "Email is mandatory !")
    @Column(unique=true)
    private String email;
    
//    @Size(min =2, max = 20, message = "Must contains atleast 2 characters")
    @NotBlank(message = "First name is mandatory !")
    private String firstname;
    
    @NotBlank(message = "Last name is mandatory !")
    private String lastname;
    
    @NotBlank(message = "Mobile No is mandatory !")
    private String mobile;
    
    @NotBlank(message = "Password is mandatory !")
    private String password;

    @NotBlank(message = "Confirm Password is mandatory !")
    private String confirmpassword;
    
    private String photo;
    
    private String status;
    
    private int role;

    
    public UserRegister(String email, String firstname, String lastname, String mobile, String password,String confirmpassword, String photo, String status, int role) {
        this.email = email;
        this.firstname = firstname;
        this.lastname = lastname;
        this.mobile = mobile;
        this.password = password;
        this.confirmpassword = confirmpassword;
        this.photo = photo;
        this.status = status;
        this.role = role;
    }

    public UserRegister() {
        
        firstname = "";
        lastname = "";
        email = "";
        mobile = "";
        password = "";
        confirmpassword = "";
        photo = "";
        status = "Active";
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoto() {
        return photo;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        this.role = role;
    }

    public String getConfirmpassword() {
        return confirmpassword;
    }

    public void setConfirmpassword(String confirmpassword) {
        this.confirmpassword = confirmpassword;
    }
    
}
