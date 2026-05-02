package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Orders;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface OrdersRepository extends JpaRepository<Orders, Integer>{
    
    @Query(value = "select * from orders where userid= :userid", nativeQuery = true)
    List<Orders> findByUserID(int userid);
}
