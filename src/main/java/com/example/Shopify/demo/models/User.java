package com.example.Shopify.demo.models;

import com.example.Shopify.demo.repositories.UserRoleMappingRepository;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.Arrays;
import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userID;

    private String email;

    private String firstname;

    private String lastname;

    private String mobile;

    private String password;

    private String photo;

    private String status;

    private int role;

    public User(String email, String firstname, String lastname, String mobile, String password, String photo, String status, int role) {
        this.email = email;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.mobile = mobile;
        this.password = password;
        this.photo = photo;
        this.status = status;
        this.role = role;
    }

    public User() {
        firstname = "";
        lastname = "";
        email = "";
        mobile = "";
        password = "";
        photo = "";
        status = "Active";
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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

    public int getRole() {
        return role;
    }

    public void setRole(int role) {
        System.out.println("This Role ID is set "+ role);
        this.role = role;
    }

    @Override
    public String toString() {
        return "{\"userID\":" + userID + ",\"firstname\":" + firstname + ", \"lastname\":\"" + lastname + "\",\"email\":\"" + email + "\",\"mobile\":\"" + mobile + "\",\"password\":\"" + password + "\",\"role\":\"" + role + "\",\"photo\":" + photo + "}";
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        System.out.println("Hello");
        int userid = this.getUserID();
        int roleid = this.getRole();
        System.out.println("User ID " + userid);
        System.out.println("Role ID " + roleid);
        String role;
        if(roleid == 1)
        {
            role = "ADMIN";
        }
        else
        {
            role = "User";
        }
        
        
        SimpleGrantedAuthority simplegrantedauthority = new SimpleGrantedAuthority(role);
        System.out.println(simplegrantedauthority);
        return Arrays.asList(simplegrantedauthority);
    }

    @Override
    public String getUsername() {
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
