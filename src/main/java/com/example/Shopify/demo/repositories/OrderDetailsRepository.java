package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Integer>{
    
}
