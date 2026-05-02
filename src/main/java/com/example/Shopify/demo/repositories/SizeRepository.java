package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.Size;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface SizeRepository extends JpaRepository<Size, Integer>{
    @Modifying
    @Transactional
    @Query(value = "delete from size where sizeid = :id", nativeQuery = true)
    public void deleteSize(int id);
}
