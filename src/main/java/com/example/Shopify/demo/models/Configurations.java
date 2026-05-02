package com.example.Shopify.demo.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Configurations {
    
    @Id @Column(length = 20)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int configurationID;
    
    @NotBlank(message="Company Name can't be blank !")
    private String companyName;
    
    @NotBlank(message="Address can't be blank !")
    private String address;
    
    @NotBlank(message="Email can't be blank !")
    private String email;
    
    @NotBlank(message="Mobile No can't be blank !")
    private String mobileNo;
    
    private int shippingCharges;
    
    private String logo;

    public Configurations(String companyName, String address, String email, String mobileNo, int shippingCharges, String logo) {
        this.companyName = companyName;
        this.address = address;
        this.email = email;
        this.mobileNo = mobileNo;
        this.shippingCharges = shippingCharges;
        this.logo = logo;
    }

    public Configurations() {
    }

    public int getConfigurationID() {
        return configurationID;
    }

    public void setConfigurationID(int configurationID) {
        this.configurationID = configurationID;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }

    public int getShippingCharges() {
        return shippingCharges;
    }

    public void setShippingCharges(int shippingCharges) {
        this.shippingCharges = shippingCharges;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
    
    @Override
    public String toString() 
    {
        return "{\"configurationID\":"+configurationID+", \"companyname\":\""+companyName+"\",\"address\":\""+address+"\",\"email\":\""+email+"\",\"mobileno\":\""+mobileNo+"\",\"shippingcharges\":\""+shippingCharges+"\",\"logo\":"+logo+"}";    
    }
    
    
    
}
