package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserWishlist;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserWishlistRepository extends JpaRepository<UserWishlist, Integer>{
    
    @Query(value = "select * from user_wishlist where productid = :id and userid= :userid", nativeQuery = true)
    UserWishlist findByProductUserID(int id,int userid);
    
    @Query(value = "select * from user_wishlist where userid= :userid", nativeQuery = true)
    List<UserWishlist> findByUserID(int userid);
    
    @Modifying
    @Transactional
    @Query(value = "delete from user_wishlist where wishlistid = :id", nativeQuery = true)
    public void deleteWishlist(int id);
}
