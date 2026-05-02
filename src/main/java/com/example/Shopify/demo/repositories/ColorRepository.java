package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Color;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ColorRepository extends JpaRepository<Color,Integer>{
    @Modifying
    @Transactional
    @Query(value = "delete from color where colorid = :id", nativeQuery = true)
    public void deleteColor(int id);
}
