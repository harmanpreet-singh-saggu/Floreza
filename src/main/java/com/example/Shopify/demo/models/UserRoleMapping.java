package com.example.Shopify.demo.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class UserRoleMapping {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userRoleMappingID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userID", referencedColumnName = "userID")
    private User userID;
    
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "userRoleID", referencedColumnName = "userRoleID")
    private UserRole userRoleID;

    public UserRoleMapping(User userID, UserRole userRoleID) {
        this.userID = userID;
        this.userRoleID = userRoleID;
    }

    public UserRoleMapping() {
    }

    public int getUserRoleMappingID() {
        return userRoleMappingID;
    }

    public void setUserRoleMappingID(int userRoleMappingID) {
        this.userRoleMappingID = userRoleMappingID;
    }

    public User getUserID() {
        return userID;
    }

    public void setUserID(User userID) {
        this.userID = userID;
    }

    public UserRole getUserRoleID() {
        return userRoleID;
    }

    public void setUserRoleID(UserRole userRoleID) {
        this.userRoleID = userRoleID;
    }
    
    @Override
    public String toString() 
    {
        return "{\"userRoleMappingID\":"+userRoleMappingID+", \"userID\":\""+userID+"\",\"userRoleID\":"+userRoleID+"}";    
    }
}
