
package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserRoleMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface UserRoleMappingRepository extends JpaRepository<UserRoleMapping, Integer>{

    @Query(value = "select * from user_role_mapping where userid = :id", nativeQuery = true)
    UserRoleMapping findByUserId(int id);
}
