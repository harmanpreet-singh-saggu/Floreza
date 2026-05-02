package com.example.Shopify.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Pincodes {
    
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int pincodeID;
    
    @NotBlank(message="Pincode can't be blank !")
    private String pincode;
    
    @NotBlank(message="Charges can't be blank !")
    private int charges;

    public Pincodes(String pincode, int charges) {
        this.pincode = pincode;
        this.charges = charges;
    }

    public Pincodes() {
    }

    public int getPincodeID() {
        return pincodeID;
    }

    public void setPincodeID(int pincodeID) {
        this.pincodeID = pincodeID;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public int getCharges() {
        return charges;
    }

    public void setCharges(int charges) {
        this.charges = charges;
    }
    
    @Override
    public String toString() 
    {
        return "{\"pincodeID\":"+pincodeID+",\"pincode\":\""+pincode+"\",\"charges\":"+charges+"}";    
    }
}
