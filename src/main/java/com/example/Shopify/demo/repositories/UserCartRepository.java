package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserCart;
import com.example.Shopify.demo.models.UserWishlist;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface UserCartRepository extends JpaRepository<UserCart, Integer>{
    
    @Query(value = "select * from user_cart where userid= :userid", nativeQuery = true)
    List<UserCart> findByUserID(int userid);
    
    @Query(value = "select * from user_cart where userid= :userid and productid= :productid", nativeQuery = true)
    UserCart findByUserProductID(int userid,int productid);
    
//    @Query(value = "SELECT cartid,c.productid, userid, quantity, sizeid, details, offer_price, price,offer_price*quantity  AS total_price FROM user_cart as c inner join products as p where c.productid=p.productid and userid= :userid", nativeQuery = true)
//    List<UserCart> findByUserID(int userid);
    
    @Modifying
    @Transactional
    @Query(value = "delete from user_cart where cartid = :id", nativeQuery = true)
    public void deleteByCartId(int id);
}
