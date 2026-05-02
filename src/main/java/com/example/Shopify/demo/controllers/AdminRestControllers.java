package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.models.Category;
import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.ProductPhotos;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.repositories.CategoryRepository;
import com.example.Shopify.demo.repositories.ProductCategoryMappingRepository;
import com.example.Shopify.demo.repositories.ProductImagesRepository;
import com.example.Shopify.demo.repositories.ProductRepository;
import jakarta.servlet.http.HttpSession;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/admin")
public class AdminRestControllers {
    
    @Autowired
    CategoryRepository CategoryRepo;
    
    @Autowired
    ProductRepository ProductRepo;
    
    @Autowired
    ProductCategoryMappingRepository ProductCategoryMappingRepo;
    
    @Autowired
    ProductImagesRepository ProductImagesRepo;
    
//    ----------------CRUD OPERATIONS OF CATEGORY-------------------------------
    
    @GetMapping("/getcategories")
    List<Category> allCategories() {
        return CategoryRepo.findAll();
    }

    @GetMapping("/getcategory/{id}")
    Optional<Category> singleCategory(@PathVariable int id) {

        Optional<Category> cat = CategoryRepo.findById(id);
        return cat;
    }
    
//    ----------------CRUD OPERATIONS OF PRODUCTS-------------------------------
    
    @GetMapping("/getproducts")
    List<Products> allproducts() {

        List<Products> pro = ProductRepo.findAll();
        return pro;
    }
}
