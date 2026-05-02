package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.ProductSpecCateValue;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface ProductSpecCateValueRepository extends JpaRepository<ProductSpecCateValue,Integer>{
    
    @Query(value = "select * from product_spec_cate_value where specification_categoryid = :id", nativeQuery = true)
    List<ProductSpecCateValue> findBySpecificationId(int id);
    
    @Query(value = "select * from product_spec_cate_value where specification_categoryid = :sid and productid = :pid", nativeQuery = true)
    List<ProductSpecCateValue> findBySpecificationAndProductId(int sid, int pid);
    
    @Query(value = "select * from product_spec_cate_value where productid = :id and not specification_categoryid in( :id1 , :id2 , :id3 )", nativeQuery = true)
    List<ProductSpecCateValue> findByProductId(int id,int id1,int id2,int id3);
    
    
    @Modifying
    @Transactional
    @Query(value = "delete from product_spec_cate_value where valueid = :id", nativeQuery = true)
    public void deleteByValueID(int id);
   
}
