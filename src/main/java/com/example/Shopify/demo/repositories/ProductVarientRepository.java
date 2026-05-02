package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.ProductVarient;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductVarientRepository extends JpaRepository<ProductVarient,Integer>{
    
    @Query(value = "select * from product_varient where colorid = :id", nativeQuery = true)
    List<ProductVarient> findByColorId(int id);
    
    @Query(value = "select * from product_varient where sizeid = :id", nativeQuery = true)
    List<ProductVarient> findBySizeId(int id);
    
    @Query(value = "select * from product_varient where productid = :id", nativeQuery = true)
    List<ProductVarient> findByProductId(int id);
    
    @Query(value = "SELECT * from product_varient WHERE productid IN (SELECT productid from product_varient WHERE colorid = :colorid OR sizeid = :sizeid);", nativeQuery = true)
    List<ProductVarient> findByProductColorSizeId(int colorid,int sizeid);
    
    @Query(value = "select * from product_varient where product_varientid IN (:mappedProducts)", nativeQuery = true)
    List<ProductVarient> findProductVarients(int[] mappedProducts);
    
    @Query(value = "select * from product_varient where productid IN (:mappedProducts)", nativeQuery = true)
    List<ProductVarient> findProductVarientsFinal(int[] mappedProducts);
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_varient where product_varientid = :id", nativeQuery = true)
    public void deleteRow(int id);
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_varient where productid = :id", nativeQuery = true)
    public void deleteByProductID(int id);

}
