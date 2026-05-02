package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Category;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    
    @Query(value = "select * from category where parentid = :id", nativeQuery = true)
    List<Category> findByParentId(int id);
}
