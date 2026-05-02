package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductSpecCateValue;
import com.example.Shopify.demo.models.ProductSpecificationCategory;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductSpecificationCategoryRepository extends JpaRepository<ProductSpecificationCategory,Integer>{
    
    @Query(value = "select * from product_specification_category where category_name = :name", nativeQuery = true)
    ProductSpecificationCategory findByCategoryName(String name);
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_specification_category where specification_categoryid = :id", nativeQuery = true)
    public void deleteSpecification(int id);
}
