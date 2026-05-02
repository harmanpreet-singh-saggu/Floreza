package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.RequestModel.AddProduct;
import com.example.Shopify.demo.models.Brand;
import com.example.Shopify.demo.models.Category;
import com.example.Shopify.demo.models.Color;
import com.example.Shopify.demo.models.Configurations;
import com.example.Shopify.demo.models.Pincodes;
import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.ProductPhotos;
import com.example.Shopify.demo.models.ProductSpecCateValue;
import com.example.Shopify.demo.models.ProductSpecificationCategory;
import com.example.Shopify.demo.models.ProductVarient;
import com.example.Shopify.demo.models.ProductVarientPhotos;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.Size;
import com.example.Shopify.demo.repositories.BrandRepository;
import com.example.Shopify.demo.repositories.CategoryRepository;
import com.example.Shopify.demo.repositories.ColorRepository;
import com.example.Shopify.demo.repositories.ConfigurationsRepository;
import com.example.Shopify.demo.repositories.PincodesRepository;
import com.example.Shopify.demo.repositories.ProductCategoryMappingRepository;
import com.example.Shopify.demo.repositories.ProductImagesRepository;
import com.example.Shopify.demo.repositories.ProductRepository;
import com.example.Shopify.demo.repositories.ProductSpecCateValueRepository;
import com.example.Shopify.demo.repositories.ProductSpecificationCategoryRepository;
import com.example.Shopify.demo.repositories.ProductVarientImagesRepository;
import com.example.Shopify.demo.repositories.ProductVarientRepository;
import com.example.Shopify.demo.repositories.SizeRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    CategoryRepository CategoryRepo;

    @Autowired
    ProductRepository ProductRepo;

    @Autowired
    ProductVarientRepository ProductVarientRepo;
    
    @Autowired
    ProductVarientImagesRepository ProductVarientPhotoRepo;

    @Autowired
    ColorRepository ColorRepo;

    @Autowired
    SizeRepository SizeRepo;
    
    @Autowired
    BrandRepository BrandRepo;
    
    @Autowired
    PincodesRepository PincodesRepo;
    
    @Autowired
    ConfigurationsRepository ConfigurationsRepo;

    @Autowired
    ProductImagesRepository ProductPhotoRepo;

    @Autowired
    ProductCategoryMappingRepository ProductCategoryMappingRepo;
    
    @Autowired
    ProductSpecificationCategoryRepository ProductSpecificationRepo;
    
    @Autowired
    ProductSpecCateValueRepository ProductSpecificationValueRepo;

    public static String UPLOAD_DIRECTORY = System.getProperty("user.dir") + "/uploads";
    String output = "";
    String output2 = "";
    String strchar = "";

//    --------------------------------------------------------------------------
    private String categoryRender() {
        List<Category> categories = CategoryRepo.findAll();

        output = "";
        if (categories.isEmpty()) {
            output += "<div class=\"alert alert-danger\" role=\"alert\">"
                    + "No Categories"
                    + "</div>";
        } else {
            output += "<ul id=myUL>";
            for (int i = 0; i < categories.size(); i++) {
                Category mainobj = categories.get(i);
                int id = mainobj.getCategoryID();
                if (mainobj.getParentid() == 0) {
                    output += "<li class=\"mt-2 mb-2\" style=\"font-size:2rem;font-weight:bold\">"
                            + "<div class=\"row\">"
                            + "<div class=\"col-sm-12 d-flex\">"
                            + mainobj.getCategoryName()
                            + "<form action=\"/admin/deletecategory/"
                            + id
                            + "\" method=\"post\">"
                            + "     <button type=\"submit\" class=\"btn btn-outline-dark text-right m-1\" target=\"_blank\"><i class=\"fa fa-trash\" aria-hidden=\"true\"></i></button>"
                            + "</form>"
                            + "<form action=\"/admin/editcategory/"
                            + id
                            + "\" method=\"post\">"
                            + "     <button type=\"submit\" class=\"btn btn-outline-dark text-right m-1\" target=\"_blank\"><i class=\"fa fa-pencil\" aria-hidden=\"true\"></i></button>"
                            + "</form>"
                            + "</div>"
                            + "</div>";

                    recursivecategory(mainobj.getCategoryID(), categories);

                    output += "</li>";
                }

            }
            output += "</ul>";
        }
        return output;
    }

    private void recursivecategory(int categoryID, List<Category> categories) {

        output += "<ul class=\"nested\">";
        for (int i = 0; i < categories.size(); i++) {
            Category mainobj = categories.get(i);
            int id = mainobj.getCategoryID();
            if (mainobj.getParentid() == categoryID) {
                output += "<li class=\"mt-2 mb-2\" style=\"font-size:1.2rem\">"
                        + "<div class=\"row\">"
                        + "<div class=\"col-sm-12 d-flex\">"
                        + mainobj.getCategoryName()
                        + "<form action=\"/admin/deletecategory/"
                        + id
                        + "\" method=\"post\">"
                        + "     <button type=\"submit\" class=\"btn btn-outline-dark text-right m-1\" target=\"_blank\"><i class=\"fa fa-trash\" aria-hidden=\"true\"></i></button>"
                        + "</form>"
                        + "<form action=\"/admin/editcategory/"
                        + id
                        + "\" method=\"post\">"
                        + "     <button type=\"submit\" class=\"btn btn-outline-dark text-right m-1\" target=\"_blank\"><i class=\"fa fa-pencil\" aria-hidden=\"true\"></i></button>"
                        + "</form>"
                        + "</div>"
                        + "</div>";

                recursivecategory(mainobj.getCategoryID(), categories);
                output += "</li>";
            }
        }
        output += "</ul>";
    }

    private String categoryOptions() {
        List<Category> categories = CategoryRepo.findAll();

        output2 = "";
        if (categories.isEmpty()) {
            output2 += "<option value=0>Parent Category</option>";
        } else {
            output2 += "<option value=0>Parent Category</option>";
            for (int i = 0; i < categories.size(); i++) {
                Category mainobj = categories.get(i);
                if (mainobj.getParentid() == 0) {
                    output2 += "<option class=\"bold\" value="
                            + mainobj.getCategoryID()
                            + "> "
                            + mainobj.getCategoryName()
                            + "</option>";

                    recursivecategoryOption(mainobj.getCategoryID(), categories);
                    strchar = "";
                }
            }
        }
        return output2;
    }

    private void recursivecategoryOption(int categoryID, List<Category> categories) {

        output2 += "<ul class=\"nested\">";
        for (int i = 0; i < categories.size(); i++) {
            Category mainobj = categories.get(i);
            if (mainobj.getParentid() == categoryID) {
                strchar += " - ";
                output2 += "<option value="
                        + mainobj.getCategoryID()
                        + "> &nbsp&nbsp&nbsp&nbsp"
                        + strchar
                        + mainobj.getCategoryName()
                        + "</option>";

                recursivecategoryOption(mainobj.getCategoryID(), categories);
                strchar = strchar.substring(0, strchar.length() - 3);
            }
        }
    }

    private void storedImage(MultipartFile file) throws IOException {
        StringBuilder fileNames = new StringBuilder();
        Path fileNameAndPath = Paths.get(UPLOAD_DIRECTORY, file.getOriginalFilename());
        fileNames.append(file.getOriginalFilename());
        Files.write(fileNameAndPath, file.getBytes());
    }

//    --------------------------------------------------------------------------
    @GetMapping("/admindashboard")
    String adminDashboard(Model model, HttpSession session) {
        return "Admin/adminDashboard";
    }

    @GetMapping("/category")
    String categoryPage(Model model) {
        output = categoryRender();
        model.addAttribute("categories", output);
        return "Admin/category";
    }

    @GetMapping("/products")
    String productsPage(Model model) {
        List<Products> products = ProductRepo.findAll();
        model.addAttribute("products", products);
        return "Admin/products";
    }

    @GetMapping("/productphotos")
    String productsPhotosPage(Model model) {
        List<ProductPhotos> productPhotos = ProductPhotoRepo.findAll();
        model.addAttribute("productphotos", productPhotos);
        return "Admin/productPhotos";
    }

    @GetMapping("/colors")
    String ColorPage(Model model) {
        List<Color> colors = ColorRepo.findAll();
        model.addAttribute("colors", colors);
        return "Admin/colors";
    }

    @GetMapping("/sizes")
    String SizePage(Model model) {
        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);
        return "Admin/sizes";
    }
    
    @GetMapping("/brands")
    String BrandPage(Model model) {
        List<Brand> brands = BrandRepo.findAll();
        model.addAttribute("brands", brands);
        return "Admin/brands";
    }
    
    @GetMapping("/pincodes")
    String PincodePage(Model model) {
        List<Pincodes> pincodes = PincodesRepo.findAll();
        model.addAttribute("pincodes", pincodes);
        return "Admin/pincodes";
    }
    
    @GetMapping("/configurations")
    String ConfigurationPage(Model model) {
        List<Configurations> configurations = ConfigurationsRepo.findAll();
        model.addAttribute("configurations", configurations);
        return "Admin/projectConfigurations";
    }

    @GetMapping("/productvarient")
    String productsVarientPage(Model model) {
        List<ProductVarient> productvarients = ProductVarientRepo.findAll();
        model.addAttribute("productvarients", productvarients);
        return "Admin/productVarient";
    }
    
    @GetMapping("/productvarientphotos")
    String productsVarientPhotosPage(Model model) {
        List<ProductVarientPhotos> productVarientPhotos = ProductVarientPhotoRepo.findAll();
        model.addAttribute("productvarientphotos", productVarientPhotos);
        return "Admin/productVarientPhotos";
    }
    
    @GetMapping("/productspecification")
    String productSpecificationPage(Model model) {
        List<ProductSpecificationCategory> productspecifications = ProductSpecificationRepo.findAll();
        model.addAttribute("productspecifications", productspecifications);
        return "Admin/productSpecifications";
    }
    
    @GetMapping("/productspecificationvalue")
    String productSpecificationValuePage(Model model) {
        List<ProductSpecCateValue> values = ProductSpecificationValueRepo.findAll();
        model.addAttribute("values", values);
        return "Admin/productSpecificationValues";
    }

    //    --------------------------------------------------------------------------
    @GetMapping("/addcategory")
    String addCategoryPage(Model model) {
        model.addAttribute("category", new Category());

        output2 = categoryOptions();
        model.addAttribute("categories", output2);

        return "Admin/addCategory";
    }

    //Handler for Add Category
    @PostMapping("/addcategory")
    String AddCategory(@Valid @ModelAttribute("category") Category cat,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model) {

        try {
            if (result.hasErrors()) {
                model.addAttribute("category", cat);
                List<Category> categories = CategoryRepo.findAll();
                model.addAttribute("allcategories", categories);

                output2 = categoryOptions();
                model.addAttribute("categories", output2);

                return "Admin/addCategory";
            } else {
                storedImage(file);
                if (cat.getCategoryID() == 0) 
                {
                    Category c = new Category();
                    c.setCategoryName(cat.getCategoryName());
                    c.setParentid(cat.getParentid());
                    c.setPhoto(file.getOriginalFilename());

                    Category CategoryResult = CategoryRepo.save(c);

                    System.out.println("Category object after save" + CategoryResult);
                } 
                else 
                {
                    Category cate = CategoryRepo.findById(cat.getCategoryID()).orElse(null);
                    cate.setCategoryName(cat.getCategoryName());
                    cate.setParentid(cat.getParentid());
                    cate.setPhoto(file.getOriginalFilename());
                    
                    Category updated = CategoryRepo.save(cate);
                }

                model.addAttribute("category", new Category());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:category";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("category", cat);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addCategory";
        }
    }

    //Handler for Delete Category
    @PostMapping("/deletecategory/{id}")
    String DeleteCategory(@PathVariable int id, Model model) {

        Category category = CategoryRepo.findById(id).orElse(null);
        if (category != null) {
            CategoryRepo.deleteById(id);
            return "redirect:/admin/category";
        }

        return "redirect:/admin/category";

    }

    //Handler for Edit Category
    @PostMapping("/editcategory/{id}")
    String EditCategory(@PathVariable int id, Model model) {

        Category category = CategoryRepo.findById(id).orElse(null);
        model.addAttribute("category", category);
        output2 = categoryOptions();
        model.addAttribute("categories", output2);

        return "Admin/addCategory";
    }

//    --------------------------------------------------------------------------
    @GetMapping("/addproduct")
    String addProductPage(Model model) {
        model.addAttribute("product", new AddProduct());
        output2 = categoryOptions();
        model.addAttribute("categories", output2);
        
        List<Brand> brands = BrandRepo.findAll();
        model.addAttribute("brands", brands);

        return "Admin/addProduct";
    }

    //Handler for Add Product
    @PostMapping("/addproduct")
    String AddProduct(@Valid @ModelAttribute("product") AddProduct product,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model) throws IOException {

        try {
            if (result.hasErrors()) {
                model.addAttribute("product", product);

                List<Category> categories = CategoryRepo.findAll();
                model.addAttribute("categories", categories);

                output2 = categoryOptions();
                model.addAttribute("categories", output2);
                
                List<Brand> brands = BrandRepo.findAll();
                model.addAttribute("brands", brands);

                return "Admin/addProduct";
            } else {
                storedImage(file);

                if (product.getProductID() == 0) {
                    Products p = new Products();
                    p.setBrandID(product.getBrandID());
                    p.setDetails(product.getDetails());
                    p.setPrice(product.getPrice());
                    p.setOfferPrice(product.getOfferPrice());
                    p.setDiscount(product.getDiscount());
                    p.setPhoto(file.getOriginalFilename());

                    Products added = ProductRepo.save(p);

                    int length = product.getCategoryID().length;
                    for (int i = 0; i < length; i++) {
                        int id = product.getCategoryID()[i];
                        Category category = CategoryRepo.findById(id).orElse(null);
                        ProductCategoryMapping pcmObject = new ProductCategoryMapping(added, category);
                        ProductCategoryMapping MappingResult = ProductCategoryMappingRepo.save(pcmObject);
                    }
                } else {
                    Products pro = ProductRepo.findById(product.getProductID()).orElse(null);
                    pro.setBrandID(product.getBrandID());
                    pro.setDetails(product.getDetails());
                    pro.setPrice(product.getPrice());
                    pro.setOfferPrice(product.getOfferPrice());
                    pro.setDiscount(product.getDiscount());
                    pro.setPhoto(file.getOriginalFilename());

                    Products updated = ProductRepo.save(pro);
                }

                model.addAttribute("product", new AddProduct());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:products";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("product", product);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");

            return "Admin/addProduct";
        }
    }

    //Handler for Delete Product
    @PostMapping("/deleteproduct/{id}")
    String DeleteProduct(@PathVariable int id, Model model) {

        Products product = ProductRepo.findById(id).orElse(null);
        
        List<ProductCategoryMapping> mappedproducts = ProductCategoryMappingRepo.findByProductId(product.getProductID());
        if (!mappedproducts.isEmpty()) {
            for (int i = 0; i < mappedproducts.size(); i++) {
                ProductCategoryMapping obj = mappedproducts.get(i);
                ProductCategoryMappingRepo.deleteMappingProduct(obj.getProductCategoryMappingID());
            }
        }
        
        List<ProductVarient> varientproducts = ProductVarientRepo.findByProductId(product.getProductID());
        if (!varientproducts.isEmpty()) {
            for (int i = 0; i < varientproducts.size(); i++) {
                ProductVarient obj = varientproducts.get(i);
                ProductVarientRepo.deleteRow(obj.getProductVarientID());
            }
        }
        
        List<ProductPhotos> productphotos = ProductPhotoRepo.findByProductId(product.getProductID());
        if (!productphotos.isEmpty()) {
            for (int i = 0; i < productphotos.size(); i++) {
                ProductPhotos obj = productphotos.get(i);
                ProductPhotoRepo.deleteRow(obj.getProductPhotosID());
            }
        }
     
        ProductRepo.deleteProduct(id);
        List<Products> products = ProductRepo.findAll();
        model.addAttribute("products", products);
        return "Admin/products";
    }

    //Handler for Edit Product
    @PostMapping("/editproduct/{id}")
    String EditProduct(@PathVariable int id, Model model) {

        Products product = ProductRepo.findById(id).orElse(null);
        model.addAttribute("product", product);

        output2 = categoryOptions();
        model.addAttribute("categories", output2);
        
        List<Brand> brands = BrandRepo.findAll();
        model.addAttribute("brands", brands);

        return "Admin/addProduct";
    }

//    --------------------------------------------------------------------------
    @GetMapping("/addproductphoto/{id}")
    String addProductPhotoPage(@PathVariable int id, Model model) {
        model.addAttribute("productphoto", new ProductPhotos());
        model.addAttribute("productID", id);
        return "Admin/addProductPhoto";
    }

    //Handler for Add Product Photo
    @PostMapping("/addproductphoto")
    String AddProductPhoto(@Valid @ModelAttribute("productphoto") ProductPhotos productphoto,
            BindingResult result,
            @RequestParam("file") MultipartFile[] file,
            @RequestParam("productID") Products productID,
            Model model) throws IOException {

        try {
            if (result.hasErrors()) {
                model.addAttribute("productphoto", productphoto);

                List<Products> products = ProductRepo.findAll();
                model.addAttribute("products", products);

                return "Admin/addProductPhoto";
            } else {
                for (int i = 0; i < file.length; i++) {
                    storedImage(file[i]);

                    if (productphoto.getProductPhotosID() == 0) {
                        ProductPhotos pp = new ProductPhotos();
                        pp.setProductID(productID);
                        pp.setPhoto(file[i].getOriginalFilename());

                        ProductPhotos added = ProductPhotoRepo.save(pp);
                    } else {
                        ProductPhotos prophoto = ProductPhotoRepo.findById(productphoto.getProductPhotosID()).orElse(null);
                        prophoto.setProductID(productphoto.getProductID());
                        prophoto.setPhoto(file[i].getOriginalFilename());

                        ProductPhotos updated = ProductPhotoRepo.save(prophoto);
                    }
                }

                model.addAttribute("productphoto", new ProductPhotos());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:productphotos";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("productphoto", productphoto);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");

            return "Admin/addProductPhoto";
        }
    }

    //Handler for Delete Product Photo
    @PostMapping("/deleteproductphoto/{id}")
    String DeleteProductPhoto(@PathVariable int id, Model model) {

        ProductPhotoRepo.deleteRow(id);
        List<ProductPhotos> productphotos = ProductPhotoRepo.findAll();
        model.addAttribute("productphotos", productphotos);
        return "Admin/productPhotos";

    }

    //Handler for Edit Product Photo
    @PostMapping("/editproductphoto/{id}")
    String EditProductPhoto(@PathVariable int id, Model model) {

        ProductPhotos productphoto = ProductPhotoRepo.findById(id).orElse(null);
        model.addAttribute("productphoto", productphoto);
        
        Products product = productphoto.getProductID();
        int proid = product.getProductID();
        
        model.addAttribute("productID", proid);
        return "Admin/addProductPhoto";
    }

//    --------------------------------------------------------------------------
    @GetMapping("/addproductvarient/{id}")
    String addProductVarientPage(@PathVariable int id, Model model) {
        model.addAttribute("productvarient", new ProductVarient());
        
        model.addAttribute("productID", id);

        List<Color> colors = ColorRepo.findAll();
        model.addAttribute("colors", colors);

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);

        return "Admin/addProductVarient";
    }

    //Handler for Add Product Varient
    @PostMapping("/addproductvarient")
    String AddProductVarient(@Valid @ModelAttribute("productvarient") ProductVarient productvarient,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            @RequestParam("productID") Products productID,
            Model model) throws IOException {

        try {
            if (result.hasErrors()) {
                model.addAttribute("productvarient", productvarient);

                model.addAttribute("productID", productID);

                List<Color> colors = ColorRepo.findAll();
                model.addAttribute("colors", colors);

                List<Size> sizes = SizeRepo.findAll();
                model.addAttribute("sizes", sizes);

                return "Admin/addProductvarient";
            }
            else 
            {
                storedImage(file);
                if (productvarient.getProductVarientID() == 0) 
                {
                    System.out.println("Added :"+productID);
                    ProductVarient pv = new ProductVarient();
                    pv.setSizeID(productvarient.getSizeID());
                    pv.setColorID(productvarient.getColorID());
                    pv.setProductID(productID);
                    pv.setPrice(productvarient.getPrice());
                    pv.setPhoto(file.getOriginalFilename());

                    ProductVarient added = ProductVarientRepo.save(pv);
                } 
                else
                {
                    System.out.println("Updated :"+productID);
                    ProductVarient provar = ProductVarientRepo.findById(productvarient.getProductVarientID()).orElse(null);
                    provar.setSizeID(productvarient.getSizeID());
                    provar.setColorID(productvarient.getColorID());
                    provar.setProductID(productID);
                    provar.setPrice(productvarient.getPrice());
                    provar.setPhoto(file.getOriginalFilename());

                    ProductVarient updated = ProductVarientRepo.save(provar);
                }

                model.addAttribute("productvarient", new ProductPhotos());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:productvarient";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("productvarient", productvarient);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");

            return "Admin/addProductVarient";
        }
    }

    //Handler for Delete Product Varient
    @PostMapping("/deleteproductvarient/{id}")
    String DeleteProductVarient(@PathVariable int id, Model model) {

        ProductVarientRepo.deleteRow(id);
        List<ProductVarient> productvarients = ProductVarientRepo.findAll();
        model.addAttribute("productvarients", productvarients);
        return "Admin/productVarient";

    }

    //Handler for Edit Product Varient
    @PostMapping("/editproductvarient/{id}")
    String EditProductVarient(@PathVariable int id, Model model) {

        ProductVarient productvarient = ProductVarientRepo.findById(id).orElse(null);
        model.addAttribute("productvarient", productvarient);
        
        Products product = productvarient.getProductID();
        int proid = product.getProductID();
        
        model.addAttribute("productID", proid);

        List<Color> colors = ColorRepo.findAll();
        model.addAttribute("colors", colors);

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);
        
        return "Admin/addProductVarient";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addcolor")
    String addColorPage(Model model) {
        model.addAttribute("COLOR", new Color());
        return "Admin/addColor";
    }

    //Handler for Add Color
    @PostMapping("/addcolor")
    String AddColor(@Valid @ModelAttribute("COLOR") Color color,
            BindingResult result,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("COLOR", color);
                return "Admin/addColor";
            }
            else
            {
                if (color.getColorID() == 0)
                {
                    Color c = new Color();
                    c.setColor(color.getColor());
                    Color added = ColorRepo.save(c);
                } 
                else
                {
                    Color c = ColorRepo.findById(color.getColorID()).orElse(null);
                    c.setColor(color.getColor());
                    Color updated = ColorRepo.save(c);
                }

                model.addAttribute("COLOR", new Color());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:colors";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("COLOR", color);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addColor";
        }
    }

    //Handler for Delete Color
    @PostMapping("/deletecolor/{id}")
    String DeleteColor(@PathVariable int id, Model model) {

        Color color = ColorRepo.findById(id).orElse(null);
        List<ProductVarient> varientProduct = ProductVarientRepo.findByColorId(color.getColorID());

        if (!varientProduct.isEmpty()) {
            for (int i = 0; i < varientProduct.size(); i++) {
                ProductVarient obj = varientProduct.get(i);
                ProductVarientRepo.deleteRow(obj.getProductVarientID());
                
            }
        }
        
        ColorRepo.deleteColor(id);
        List<Color> colors = ColorRepo.findAll();
        model.addAttribute("colors", colors);
        return "Admin/colors";

    }

    //Handler for Edit Color
    @PostMapping("/editcolor/{id}")
    String EditColor(@PathVariable int id, Model model) {

        Color color = ColorRepo.findById(id).orElse(null);
        model.addAttribute("COLOR", color);
        
        return "Admin/addColor";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addsize")
    String addSizePage(Model model) {
        model.addAttribute("SIZE", new Size());
        return "Admin/addSize";
    }

    //Handler for Add Size
    @PostMapping("/addsize")
    String AddSize(@Valid @ModelAttribute("SIZE") Size size,
            BindingResult result,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("SIZE", size);
                return "Admin/addSize";
            }
            else
            {
                if (size.getSizeID() == 0)
                {
                    Size s = new Size();
                    s.setSize(size.getSize());
                    Size added = SizeRepo.save(s);
                } 
                else
                {
                    Size s = SizeRepo.findById(size.getSizeID()).orElse(null);
                    s.setSize(size.getSize());
                    Size updated = SizeRepo.save(s);
                }

                model.addAttribute("SIZE", new Size());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:sizes";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("SIZE", size);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addSize";
        }
    }

    //Handler for Delete Size
    @PostMapping("/deletesize/{id}")
    String DeleteSize(@PathVariable int id, Model model) {

        Size size = SizeRepo.findById(id).orElse(null);
        List<ProductVarient> varientProduct = ProductVarientRepo.findBySizeId(size.getSizeID());

        if (!varientProduct.isEmpty()) {
            for (int i = 0; i < varientProduct.size(); i++) {
                ProductVarient obj = varientProduct.get(i);
                ProductVarientRepo.deleteRow(obj.getProductVarientID());
            }
        }
   
        SizeRepo.deleteSize(id);
        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);
        return "Admin/sizes";

    }

    //Handler for Edit Size
    @PostMapping("/editsize/{id}")
    String EditSize(@PathVariable int id, Model model) {

        Size size = SizeRepo.findById(id).orElse(null);
        model.addAttribute("SIZE", size);
        
        return "Admin/addSize";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addbrand")
    String addBrandPage(Model model) {
        model.addAttribute("BRAND", new Brand());
        return "Admin/addBrand";
    }

    //Handler for Add Brand
    @PostMapping("/addbrand")
    String AddBrand(@Valid @ModelAttribute("BRAND") Brand brand,
            BindingResult result,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("BRAND", brand);
                return "Admin/addBrand";
            }
            else
            {
                if (brand.getBrandID() == 0)
                {
                    Brand b = new Brand();
                    b.setBrand(brand.getBrand());
                    Brand added = BrandRepo.save(b);
                } 
                else
                {
                    Brand b = BrandRepo.findById(brand.getBrandID()).orElse(null);
                    b.setBrand(brand.getBrand());
                    Brand updated = BrandRepo.save(b);
                }

                model.addAttribute("BRAND", new Brand());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:brands";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("BRAND", brand);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addBrand";
        }
    }

    //Handler for Delete Brand
    @PostMapping("/deletebrand/{id}")
    String DeleteBrand(@PathVariable int id, Model model) {

        Brand brand = BrandRepo.findById(id).orElse(null);
        List<Products> brandProduct = ProductRepo.findByBrandId(brand.getBrandID());

        if (!brandProduct.isEmpty()) {
            for (int i = 0; i < brandProduct.size(); i++) {
                Products obj = brandProduct.get(i);
                ProductVarientRepo.deleteByProductID(obj.getProductID());
            }
        }
   
        BrandRepo.deleteBrand(id);
        List<Brand> brands = BrandRepo.findAll();
        model.addAttribute("brands", brands);
        return "Admin/brands";

    }

    //Handler for Edit Brand
    @PostMapping("/editbrand/{id}")
    String EditBrand(@PathVariable int id, Model model) {

        Brand brand = BrandRepo.findById(id).orElse(null);
        model.addAttribute("BRAND", brand);
        
        return "Admin/addBrand";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addproductspecification")
    String addProductSpecificationPage(Model model) {
        model.addAttribute("SPECIFICATION", new ProductSpecificationCategory());
        return "Admin/addProductSpecification";
    }

    //Handler for Add Product Specification
    @PostMapping("/addproductspecification")
    String AddProductSpecification(@Valid @ModelAttribute("SPECIFICATION") ProductSpecificationCategory specification,
            BindingResult result,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("SPECIFICATION", specification);
                return "Admin/addProductSpecification";
            }
            else
            {
                if (specification.getSpecificationCategoryID() == 0)
                {
                    ProductSpecificationCategory ps = new ProductSpecificationCategory();
                    ps.setCategoryName(specification.getCategoryName());
                    ProductSpecificationCategory added = ProductSpecificationRepo.save(ps);
                } 
                else
                {
                    ProductSpecificationCategory ps = ProductSpecificationRepo.findById(specification.getSpecificationCategoryID()).orElse(null);
                    ps.setCategoryName(specification.getCategoryName());
                    ProductSpecificationCategory updated = ProductSpecificationRepo.save(ps);
                }

                model.addAttribute("SPECIFICATION", new ProductSpecificationCategory());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:productspecification";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("SPECIFICATION", specification);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/productspecification";
        }
    }

    //Handler for Delete Product Specification
    @PostMapping("/deletespecification/{id}")
    String DeleteProductSpecification(@PathVariable int id, Model model) {

        ProductSpecificationCategory ProductSpecificationCategory = ProductSpecificationRepo.findById(id).orElse(null);
        List<ProductSpecCateValue> specValues = ProductSpecificationValueRepo.findBySpecificationId(ProductSpecificationCategory.getSpecificationCategoryID());

        if (!specValues.isEmpty()) {
            for (int i = 0; i < specValues.size(); i++) {
                ProductSpecCateValue obj = specValues.get(i);
                ProductSpecificationValueRepo.deleteByValueID(obj.getValueID());
            }
        }
   
        ProductSpecificationRepo.deleteSpecification(id);
        List<ProductSpecificationCategory> allspecifications = ProductSpecificationRepo.findAll();
        model.addAttribute("productspecifications", allspecifications);
        return "Admin/productSpecifications";

    }

    //Handler for Edit Product Specification
    @PostMapping("/editspecification/{id}")
    String EditProductSpecification(@PathVariable int id, Model model) {

        ProductSpecificationCategory productspecification = ProductSpecificationRepo.findById(id).orElse(null);
        model.addAttribute("SPECIFICATION", productspecification);
        
        return "Admin/addProductSpecification";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addvalue/{id}")
    String addProductSpecificationValuePage(@PathVariable int id, Model model) {
        
        model.addAttribute("VALUE", new ProductSpecCateValue());
        
        model.addAttribute("productID", id);

        List<ProductSpecificationCategory> specifications = ProductSpecificationRepo.findAll();
        model.addAttribute("specifications", specifications);

        return "Admin/addProductSpecificationValue";
    }

    //Handler for Add Product Specification Value
    @PostMapping("/addvalue")
    String AddProductSpecificationValue(@Valid @ModelAttribute("VALUE") ProductSpecCateValue specificationvalue,
            BindingResult result,
            @RequestParam("productID") Products productID,
            Model model) throws IOException {

        try {
            if (result.hasErrors()) {
                model.addAttribute("VALUE", specificationvalue);

                model.addAttribute("productID", productID);

                List<ProductSpecificationCategory> specifications = ProductSpecificationRepo.findAll();
                model.addAttribute("specifications", specifications);

                return "Admin/addProductSpecificationValue";
            }
            else 
            {
                if (specificationvalue.getValueID() == 0) 
                {
                    ProductSpecCateValue pv = new ProductSpecCateValue();
                    pv.setSpecificationCategoryID(specificationvalue.getSpecificationCategoryID());
                    pv.setProductID(productID);
                    pv.setValue(specificationvalue.getValue());

                    ProductSpecCateValue added = ProductSpecificationValueRepo.save(pv);
                } 
                else
                {
                    ProductSpecCateValue pv = ProductSpecificationValueRepo.findById(specificationvalue.getValueID()).orElse(null);
                    pv.setSpecificationCategoryID(specificationvalue.getSpecificationCategoryID());
                    pv.setProductID(productID);
                    pv.setValue(specificationvalue.getValue());

                    ProductSpecCateValue updated = ProductSpecificationValueRepo.save(pv);
                }

                model.addAttribute("VALUE", new ProductSpecCateValue());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:products";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("VALUE", specificationvalue);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");

            return "Admin/addProductSpecificationValue";
        }
    }

    //Handler for Delete Product Specification Value
    @PostMapping("/deletevalue/{id}")
    String DeleteProductSpecificationValue(@PathVariable int id, Model model) {

        ProductSpecificationValueRepo.deleteByValueID(id);
        List<ProductSpecCateValue> values = ProductSpecificationValueRepo.findAll();
        model.addAttribute("values", values);
        return "Admin/productSpecificationValues";

    }

    //Handler for Edit Product Specification Value
    @PostMapping("/editvalue/{id}")
    String EditProductSpecificationValue(@PathVariable int id, Model model) {

        ProductSpecCateValue value = ProductSpecificationValueRepo.findById(id).orElse(null);
        model.addAttribute("VALUE", value);
        
        Products product = value.getProductID();
        int proid = product.getProductID();
        
        model.addAttribute("productID", proid);

        List<ProductSpecificationCategory> specifications = ProductSpecificationRepo.findAll();
        model.addAttribute("specifications", specifications);
        
        return "Admin/addProductSpecificationValue";
    }

//    --------------------------------------------------------------------------
    @GetMapping("/addproductvarientphoto/{productid}/{varientid}")
    String addProductVarientPhotoPage(@PathVariable int productid,@PathVariable int varientid, Model model) {
        model.addAttribute("productvarientphoto", new ProductVarientPhotos());
        
        model.addAttribute("productID", productid);
        model.addAttribute("productVarientID", varientid);
        
        return "Admin/addProductVarientPhoto";
    }

    //Handler for Add Product Varient Photo
    @PostMapping("/addproductvarientphoto")
    String AddProductVarientPhoto(@Valid @ModelAttribute("productvarientphoto") ProductVarientPhotos productvarientphoto,
            BindingResult result,
            @RequestParam("file") MultipartFile[] file,
            @RequestParam("productID") Products productID,
            @RequestParam("productVarientID") ProductVarient productVarientID,
            Model model) throws IOException {

        try {
            if (result.hasErrors()) 
            {
                model.addAttribute("productvarientphoto", productvarientphoto);
                return "Admin/addProductVarientPhoto";
            } 
            else {
                for (int i = 0; i < file.length; i++) {
                    storedImage(file[i]);

                    if (productvarientphoto.getProductVarientPhotosID() == 0) 
                    {
                        ProductVarientPhotos pvp = new ProductVarientPhotos();
                        pvp.setProductID(productID);
                        pvp.setProductVarientID(productVarientID);
                        pvp.setPhoto(file[i].getOriginalFilename());

                        ProductVarientPhotos added = ProductVarientPhotoRepo.save(pvp);
                    } 
                    else 
                    {
                        ProductVarientPhotos pvp = ProductVarientPhotoRepo.findById(productvarientphoto.getProductVarientPhotosID()).orElse(null);
                        pvp.setProductID(productID);
                        pvp.setProductVarientID(productVarientID);
                        pvp.setPhoto(file[i].getOriginalFilename());

                        ProductVarientPhotos updated = ProductVarientPhotoRepo.save(pvp);
                    }
                }

                model.addAttribute("productvarientphoto", new ProductVarientPhotos());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:productvarientphotos";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("productvarientphoto", productvarientphoto);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");

            return "Admin/addProductVarientPhoto";
        }
    }

    //Handler for Delete Product Varient Photo
    @PostMapping("/deleteproductvarientphoto/{id}")
    String DeleteProductVarientPhoto(@PathVariable int id, Model model) {

        ProductVarientPhotoRepo.deleteRow(id);
        List<ProductVarientPhotos> productvarientphotos = ProductVarientPhotoRepo.findAll();
        model.addAttribute("productvarientphotos", productvarientphotos);
        return "Admin/productVarientPhotos";

    }

    //Handler for Edit Product Varient Photo
    @PostMapping("/editproductvarientphoto/{id}")
    String EditProductVarientPhoto(@PathVariable int id, Model model) {

        ProductVarientPhotos productvarientphoto = ProductVarientPhotoRepo.findById(id).orElse(null);
        model.addAttribute("productvarientphoto", productvarientphoto);
        
        Products product = productvarientphoto.getProductID();
        int proid = product.getProductID();
        
        ProductVarient productvarient = productvarientphoto.getProductVarientID();
        int provarid = productvarient.getProductVarientID();
        
        model.addAttribute("productID", proid);
        model.addAttribute("productVarientID", provarid);
        
        return "Admin/addProductVarientPhoto";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addpincode")
    String addPincodePage(Model model) {
        model.addAttribute("PINCODE", new Pincodes());
        return "Admin/addPincode";
    }

    //Handler for Add Pincode
    @PostMapping("/addpincode")
    String AddPincode(@Valid @ModelAttribute("PINCODE") Pincodes pincode,
            BindingResult result,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("PINCODE", pincode);
                return "Admin/addPincode";
            }
            else
            {
                if (pincode.getPincodeID() == 0)
                {
                    Pincodes pin = new Pincodes();
                    pin.setPincode(pincode.getPincode());
                    pin.setCharges(pincode.getCharges());
                    Pincodes added = PincodesRepo.save(pin);
                } 
                else
                {
                    Pincodes pin = PincodesRepo.findById(pincode.getPincodeID()).orElse(null);
                    pin.setPincode(pincode.getPincode());
                    pin.setCharges(pincode.getCharges());
                    Pincodes updated = PincodesRepo.save(pin);
                }

                model.addAttribute("PINCODE", new Pincodes());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:pincodes";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("PINCODE", pincode);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addPincode";
        }
    }

    //Handler for Delete Pincode
    @PostMapping("/deletepincode/{id}")
    String DeletePincode(@PathVariable int id, Model model) {
   
        PincodesRepo.deleteById(id);
        List<Pincodes> pincodes = PincodesRepo.findAll();
        model.addAttribute("pincodes", pincodes);
        return "Admin/pincodes";

    }

    //Handler for Edit Pincode
    @PostMapping("/editpincode/{id}")
    String EditPincode(@PathVariable int id, Model model) {

        Pincodes pincode = PincodesRepo.findById(id).orElse(null);
        model.addAttribute("PINCODE", pincode);
        
        return "Admin/addPincode";
    }

//    --------------------------------------------------------------------------
    
    @GetMapping("/addconfiguration")
    String addconfigurationPage(Model model) {
        model.addAttribute("configuration", new Configurations());
        return "Admin/addConfiguration";
    }

    //Handler for Add Configuration
    @PostMapping("/addconfiguration")
    String AddConfiguration(@Valid @ModelAttribute("configuration") Configurations configuration,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model) {

        try 
        {
            if (result.hasErrors()) 
            {
                model.addAttribute("configuration", configuration);
                return "Admin/addConfiguration";
            }
            else
            {
                storedImage(file);
                if (configuration.getConfigurationID() == 0)
                {
                    Configurations con = new Configurations();
                    con.setCompanyName(configuration.getCompanyName());
                    con.setAddress(configuration.getAddress());
                    con.setEmail(configuration.getEmail());
                    con.setMobileNo(configuration.getMobileNo());
                    con.setShippingCharges(configuration.getShippingCharges());
                    con.setLogo(file.getOriginalFilename());
                    
                    Configurations added = ConfigurationsRepo.save(con);
                } 
                else
                {
                    Configurations con = ConfigurationsRepo.findById(configuration.getConfigurationID()).orElse(null);
                    con.setCompanyName(configuration.getCompanyName());
                    con.setAddress(configuration.getAddress());
                    con.setEmail(configuration.getEmail());
                    con.setMobileNo(configuration.getMobileNo());
                    con.setShippingCharges(configuration.getShippingCharges());
                    con.setLogo(file.getOriginalFilename());
                    
                    Configurations updated = ConfigurationsRepo.save(con);
                }

                model.addAttribute("configuration", new Configurations());
                model.addAttribute("messagecontent", "Added Successfully");
                model.addAttribute("messagetype", "alert-success");

                return "redirect:configurations";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("configuration", configuration);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "Admin/addConfiguration";
        }
    }

    //Handler for Delete Configuration
    @PostMapping("/deleteconfiguration/{id}")
    String DeleteConfiguration(@PathVariable int id, Model model) {
   
        ConfigurationsRepo.deleteById(id);
        List<Configurations> configurations = ConfigurationsRepo.findAll();
        model.addAttribute("configurations", configurations);
        return "Admin/projectConfigurations";

    }

    //Handler for Edit Configuration
    @PostMapping("/editconfiguration/{id}")
    String EditConfiguration(@PathVariable int id, Model model) {

        Configurations configuration = ConfigurationsRepo.findById(id).orElse(null);
        model.addAttribute("configuration", configuration);
        
        return "Admin/addConfiguration";
    }

//    --------------------------------------------------------------------------
}
