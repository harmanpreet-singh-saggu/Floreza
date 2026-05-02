package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Pincodes;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface PincodesRepository extends JpaRepository<Pincodes, Integer>{
    
    @Query(value = "select * from pincodes where pincode = :pincode", nativeQuery = true)
    Pincodes findByPincode(int pincode);
}
