package com.example.Shopify.demo.repositories;

import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole,Integer>{

}
