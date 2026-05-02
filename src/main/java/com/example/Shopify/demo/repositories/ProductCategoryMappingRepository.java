/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductCategoryMapping;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


public interface ProductCategoryMappingRepository extends JpaRepository<ProductCategoryMapping, Integer>{

    @Query(value = "select * from product_category_mapping where productid = :id", nativeQuery = true)
    List<ProductCategoryMapping> findByProductId(int id);
    
    @Query(value = "select * from product_category_mapping where productid = :id", nativeQuery = true)
    ProductCategoryMapping findByProId(int id);
    
    @Query(value = "select * from product_category_mapping where categoryid = :id", nativeQuery = true)
    List<ProductCategoryMapping> findByCategoryId(int id);
    
    @Query(value = "SELECT pc.product_category_mappingid,pc.categoryid,pc.productid,p.details FROM product_category_mapping AS pc INNER JOIN products AS p ON pc.productid=p.productid and pc.categoryid= :id LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<ProductCategoryMapping> findByCategoryIdWithLimitOffset(int id, int limit,int offset);
    
    @Query(value = "select * from product_category_mapping where productid IN (:mappedProducts) and categoryid = :id", nativeQuery = true)
    List<ProductCategoryMapping> findMappedProducts(int[] mappedProducts,int id);
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_category_mapping where product_category_mappingid = :id", nativeQuery = true)
    public void deleteMappingProduct(int id);
}
