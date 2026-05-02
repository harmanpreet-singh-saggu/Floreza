package com.example.Shopify.demo.Service;

import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailService implements UserDetailsService{

    @Autowired
    private UserRepository userRepo;
    
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        
        User user;
        //Load user from database DB
//        User us = userRepo.findByEmail(username).orElseThrow(() -> new RuntimeException("User not found!!"));
        user = userRepo.findByEmail(username);
        return user;
    }
    
}
