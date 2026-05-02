package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.UserDetails;
import com.example.Shopify.demo.models.UserWishlist;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface UserDetailsRepository extends JpaRepository<UserDetails, Integer>{
    
    @Query(value = "select * from user_details where userid= :userid", nativeQuery = true)
    List<UserDetails> findByUserID(int userid);
    
}
