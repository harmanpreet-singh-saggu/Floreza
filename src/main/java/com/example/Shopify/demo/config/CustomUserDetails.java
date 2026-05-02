package com.example.Shopify.demo.config;

import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserRole;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import java.util.Arrays;
import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class CustomUserDetails implements UserDetails{

    private User user;
    
    @Autowired
    UserRoleRepository UserRoleRepo;

    public CustomUserDetails(User user) {
        this.user = user;
    }
    
    
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        int useroleid = user.getRole();
        
        UserRole USERROLE = UserRoleRepo.findById(useroleid).orElse(null);
        SimpleGrantedAuthority simplegrantedauthority = new SimpleGrantedAuthority(USERROLE.getRole());
        
        System.out.println(simplegrantedauthority);
        return Arrays.asList(simplegrantedauthority);
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getEmail();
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
