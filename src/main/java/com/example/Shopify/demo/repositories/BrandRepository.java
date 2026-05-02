package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Brand;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BrandRepository extends JpaRepository<Brand,Integer>{
    
    @Modifying
    @Transactional
    @Query(value = "delete from brand where brandid = :id", nativeQuery = true)
    public void deleteBrand(int id);
}
