package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.Security.JwtHelper;
import com.example.Shopify.demo.models.JwtRequest;
import com.example.Shopify.demo.models.JwtResponse;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserRole;
import com.example.Shopify.demo.models.UserRoleMapping;
import com.example.Shopify.demo.repositories.ProductRepository;
import com.example.Shopify.demo.repositories.UserRepository;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.Shopify.demo.repositories.UserRoleMappingRepository;
import java.util.ArrayList;
import org.springframework.ui.Model;


@RestController
public class AuthController {
    
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager manager;
    
    @Autowired
    private UserRepository userRepo;
    
    @Autowired
    private UserRoleRepository userRoleRepo;
    
    @Autowired
    private UserRoleMappingRepository userRoleMappingRepo;
    
    @Autowired
    private JwtHelper helper;
    
    @Autowired
    ProductRepository ProductRepo;

    private Logger logger = LoggerFactory.getLogger(AuthController.class);


    @PostMapping("/login")
    public ResponseEntity<JwtResponse> login(@RequestBody JwtRequest request) {

        System.out.println(request.getEmail());
        System.out.println(request.getPassword());
        
        this.doAuthenticate(request.getEmail(), request.getPassword());


        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
        String token = this.helper.generateToken(userDetails);

        JwtResponse response = JwtResponse.builder()
                .jwtToken(token)
                .username(userDetails.getUsername()).build();
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    
    @PostMapping("/userlogin")
    public ResponseEntity<JwtResponse> userLogin(@RequestParam String email,
            @RequestParam String password) {

        
        this.doAuthenticate(email, password);


        UserDetails userDetails = userDetailsService.loadUserByUsername(email);
        String token = this.helper.generateToken(userDetails);

        System.out.println(userDetails.getUsername());
        
        User userEmail = userRepo.findByEmail(email);
        UserRoleMapping role = userRoleMappingRepo.findById(userEmail.getUserID()).orElse(null);
        System.out.println(role.getUserRoleID().getRole());
        
        String ans = "success";
        JwtResponse response = JwtResponse.builder()
                .jwtToken(token)
                .username(userDetails.getUsername())
                .role(role.getUserRoleID().getRole())
                .build();
        
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
    
    
    private void doAuthenticate(String email, String password) {

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);
        try {
            manager.authenticate(authentication);


        } catch (BadCredentialsException e) {
            throw new BadCredentialsException(" Invalid Username or Password  !!");
        }

    }

    
    @PostMapping("/searchproduct")
    List<Products> searchProducts(@RequestParam String productsearch,
            Model model) {
        
        List<Products> searched = ProductRepo.searchProduct(productsearch);    
        return searched;
    }
    
    @ExceptionHandler(BadCredentialsException.class)
    public String exceptionHandler() {
      
        return "{\"result\":\"Credentials Invalid !!\",\"jwtToken\":\"null\"}";
    }
}
