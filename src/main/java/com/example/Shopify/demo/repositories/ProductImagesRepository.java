package com.example.Shopify.demo.repositories;


import com.example.Shopify.demo.models.ProductPhotos;
import com.example.Shopify.demo.models.Products;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductImagesRepository extends JpaRepository<ProductPhotos, Integer>{
//    DELETE FROM `floreza`.`product_photos` WHERE (`product_photosid` = '2');
    
    @Query(value = "select * from product_photos where productid = :id", nativeQuery = true)
    List<ProductPhotos> findByProductId(int id);
    
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_photos where product_photosid = :id", nativeQuery = true)
    public void deleteRow(int id);
}
