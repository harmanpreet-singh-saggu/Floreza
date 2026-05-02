package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;

@Entity
public class UserDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userDetailsID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private User userID;
    
    @NotBlank(message="Address can't be blank !")
    private String address;
    
    @NotBlank(message="City can't be blank !")
    private String city;
    
    @NotBlank(message="Country can't be blank !")
    private String country;

    public UserDetails(User userID, String address, String city, String country) {
        this.userID = userID;
        this.address = address;
        this.city = city;
        this.country = country;
    }

    public UserDetails() {
    }

    public int getUserDetailsID() {
        return userDetailsID;
    }

    public void setUserDetailsID(int userDetailsID) {
        this.userDetailsID = userDetailsID;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }
    
    @Override
    public String toString() 
    {
        return "{\"userDetailsID\":"+userDetailsID+", \"userID\":\""+userID+"\",\"address\":\""+address+"\",\"city\":\""+city+"\",\"country\":"+country+"}";    
    }
}
