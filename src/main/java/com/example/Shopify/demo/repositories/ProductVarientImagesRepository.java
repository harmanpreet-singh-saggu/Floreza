package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductPhotos;
import com.example.Shopify.demo.models.ProductVarientPhotos;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductVarientImagesRepository extends JpaRepository<ProductVarientPhotos, Integer>{
    
    @Query(value = "select * from product_varient_photos where product_varientid = :id", nativeQuery = true)
    List<ProductVarientPhotos> findByVarientId(int id);
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_varient_photos where product_varient_photosid = :id", nativeQuery = true)
    public void deleteRow(int id);
}
