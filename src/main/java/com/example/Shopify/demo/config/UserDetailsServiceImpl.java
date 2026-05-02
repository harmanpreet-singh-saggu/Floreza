package com.example.Shopify.demo.config;

import com.example.Shopify.demo.config.CustomUserDetails;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class UserDetailsServiceImpl implements UserDetailsService{

    // Depdency Injection
    @Autowired
    UserRepository UserRepo;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        User user = UserRepo.getUserByUserName(username);
        
        if(user == null)
        {
            throw new UsernameNotFoundException("Could not found user!!");
        }
        
        CustomUserDetails customuserdetails = new CustomUserDetails(user);
        return customuserdetails;
    }
    
}
