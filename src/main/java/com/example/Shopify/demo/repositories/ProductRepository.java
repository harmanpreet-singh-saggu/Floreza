package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.Products;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Products, Integer> {
    
    @Modifying
    @Transactional
    @Query(value = "delete from products where productid = :id", nativeQuery = true)
    public void deleteProduct(int id);
    
    @Query(value = "select * from products where productid IN (:mappedProducts)", nativeQuery = true)
    List<Products> findProducts(int[] mappedProducts);
    
    @Query(value = "select * from products LIMIT :limit OFFSET :offset", nativeQuery = true)
    List<Products> findProductsByLimits(int offset, int limit);
    
    @Query(value = "select * from products where brandid = :id", nativeQuery = true)
    List<Products> findByBrandId(int id);
    
    @Query(value = "select * from products where details LIKE CONCAT('%', :name, '%')", nativeQuery = true)
    List<Products> searchProduct(String name);
    
    @Query(value = "select * from products where productid IN (:mappedProducts) and brandid = :id", nativeQuery = true)
    List<Products> findByProductBrandId(int[] mappedProducts,int id);
    
    @Query(value = "select * from products where productid IN (:productids) and brandid = :id", nativeQuery = true)
    List<Products> findByProductAndBrandId(int id,int []productids);
}
