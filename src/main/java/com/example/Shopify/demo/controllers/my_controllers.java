package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.RequestModel.DoFilter;
import com.example.Shopify.demo.RequestModel.UserLogin;
import com.example.Shopify.demo.RequestModel.UserRegister;
import com.example.Shopify.demo.RequestModel.selectionSizeQuantity;
import com.example.Shopify.demo.Security.JwtHelper;
import static com.example.Shopify.demo.controllers.AdminController.UPLOAD_DIRECTORY;
import com.example.Shopify.demo.models.Brand;
import com.example.Shopify.demo.models.Category;
import com.example.Shopify.demo.models.Color;
import com.example.Shopify.demo.models.Configurations;
import com.example.Shopify.demo.models.JwtResponse;
import com.example.Shopify.demo.models.ProductCategoryMapping;
import com.example.Shopify.demo.models.ProductPhotos;
import com.example.Shopify.demo.models.ProductSpecCateValue;
import com.example.Shopify.demo.models.ProductSpecificationCategory;
import com.example.Shopify.demo.models.ProductVarient;
import com.example.Shopify.demo.models.ProductVarientPhotos;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.Size;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserRole;
import com.example.Shopify.demo.models.UserRoleMapping;
import com.example.Shopify.demo.models.UserWishlist;
import com.example.Shopify.demo.repositories.BrandRepository;
import com.example.Shopify.demo.repositories.CategoryRepository;
import com.example.Shopify.demo.repositories.ColorRepository;
import com.example.Shopify.demo.repositories.ConfigurationsRepository;
import com.example.Shopify.demo.repositories.ProductCategoryMappingRepository;
import com.example.Shopify.demo.repositories.ProductImagesRepository;
import com.example.Shopify.demo.repositories.ProductRepository;
import com.example.Shopify.demo.repositories.ProductSpecCateValueRepository;
import com.example.Shopify.demo.repositories.ProductSpecificationCategoryRepository;
import com.example.Shopify.demo.repositories.ProductVarientImagesRepository;
import com.example.Shopify.demo.repositories.ProductVarientRepository;
import com.example.Shopify.demo.repositories.SizeRepository;
import com.example.Shopify.demo.repositories.UserRepository;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;
import com.example.Shopify.demo.repositories.UserRoleMappingRepository;
import com.example.Shopify.demo.repositories.UserWishlistRepository;
import java.io.FileOutputStream;
import java.io.IOException;
import static java.lang.Integer.parseInt;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class my_controllers {

    // Depdency Injection
    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private JwtHelper helper;

    @Autowired
    CategoryRepository CategoryRepo;

    @Autowired
    ProductRepository ProductRepo;

    @Autowired
    ProductImagesRepository ProductPhotosRepo;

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
    ProductCategoryMappingRepository ProductCategoryMappingRepo;

    @Autowired
    UserRepository UserRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    UserRoleRepository UserRoleRepo;

    @Autowired
    UserRoleMappingRepository UserRoleMappingRepo;

    @Autowired
    ProductSpecificationCategoryRepository ProductSpecificationRepo;

    @Autowired
    ProductSpecCateValueRepository ProductSpecificationValueRepo;

    @Autowired
    UserWishlistRepository UserWishlistRepo;

    @Autowired
    ConfigurationsRepository ConfigurationsRepo;

    @GetMapping("/")
    String indexpage(Model model, Principal principal) {

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        List<Products> products = ProductRepo.findAll();
        model.addAttribute("products", products);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "index";
    }

    @GetMapping("/contactus")
    String contactUspage(Model model, Principal principal) {

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "contactUs";
    }

    @GetMapping("/faqs")
    String faqspage(Model model, Principal principal) {

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "faqs";
    }

    @GetMapping("/403error")
    String error() {
        return "403Error";
    }

    @GetMapping("/productdetails/{id}")
    String productsDetailsPage(@PathVariable int id, Model model, Principal principal) {
        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);
        if (status == false) {
            model.addAttribute("userwishlist", 0);
        } else {
            Products p = ProductRepo.findById(id).orElse(null);
            String username = principal.getName();
            User userinfo = UserRepo.findByEmail(username);
            UserWishlist userwishlist = UserWishlistRepo.findByProductUserID(p.getProductID(), userinfo.getUserID());
            if (userwishlist == null) {
                model.addAttribute("userwishlist", 0);
            } else {
                model.addAttribute("userwishlist", 1);
            }
        }

        List<ProductPhotos> productphotos = ProductPhotosRepo.findByProductId(id);
        model.addAttribute("productphotos", productphotos);

        List<ProductVarient> productvarients = ProductVarientRepo.findByProductId(id);
        model.addAttribute("productvarients", productvarients);
        model.addAttribute("length", productvarients.size());

        Products product = ProductRepo.findById(id).orElse(null);
        model.addAttribute("product", product);

        ProductSpecificationCategory productspecificationID = ProductSpecificationRepo.findByCategoryName("Product Details");
        List<ProductSpecCateValue> productDetails = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID.getSpecificationCategoryID(), id);
        model.addAttribute("productDetails", productDetails);

        ProductSpecificationCategory productspecificationID2 = ProductSpecificationRepo.findByCategoryName("Size & Fit");
        List<ProductSpecCateValue> sizefit = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID2.getSpecificationCategoryID(), id);
        model.addAttribute("sizefit", sizefit);

        ProductSpecificationCategory productspecificationID3 = ProductSpecificationRepo.findByCategoryName("Material & Care");
        List<ProductSpecCateValue> materialcare = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID3.getSpecificationCategoryID(), id);
        model.addAttribute("materialcare", materialcare);

        List<ProductSpecCateValue> specifications = ProductSpecificationValueRepo.findByProductId(id, productspecificationID.getSpecificationCategoryID(), productspecificationID2.getSpecificationCategoryID(), productspecificationID3.getSpecificationCategoryID());
        model.addAttribute("specifications", specifications);

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);

        model.addAttribute("SELECTION", new selectionSizeQuantity());
        model.addAttribute("productID", id);

        renderingDetails(model, id);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);
        
//        ProductCategoryMapping pcm = ProductCategoryMappingRepo.findByProId(id);
//        int catID = parseInt(pcm.getCategoryID().toString());
//        
//        Category CATEGORY = CategoryRepo.findById(catID).orElse(null);
//        String name = CATEGORY.getCategoryName();
//        model.addAttribute("CN", name);

        return "productDetails";
    }

    @GetMapping("/productvarientdetails/{varientid}/{productid}")
    String productVarientDetailsPage(@PathVariable int varientid,
            @PathVariable int productid,
            Model model,
            Principal principal) {

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);
        if (status == false) {
            model.addAttribute("userwishlist", 0);
        } else {
            Products p = ProductRepo.findById(productid).orElse(null);
            String username = principal.getName();
            User userinfo = UserRepo.findByEmail(username);
            UserWishlist userwishlist = UserWishlistRepo.findByProductUserID(p.getProductID(), userinfo.getUserID());
            if (userwishlist == null) {
                model.addAttribute("userwishlist", 0);
            } else {
                model.addAttribute("userwishlist", 1);
            }
        }

        List<ProductVarientPhotos> productvarientphotos = ProductVarientPhotoRepo.findByVarientId(varientid);
        model.addAttribute("productvarientphotos", productvarientphotos);

        List<ProductVarient> productvarients = ProductVarientRepo.findByProductId(productid);
        model.addAttribute("productvarients", productvarients);
        model.addAttribute("length", productvarients.size());

        Products product = ProductRepo.findById(productid).orElse(null);
        model.addAttribute("product", product);

        ProductSpecificationCategory productspecificationID = ProductSpecificationRepo.findByCategoryName("Product Details");
        List<ProductSpecCateValue> productDetails = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID.getSpecificationCategoryID(), productid);
        model.addAttribute("productDetails", productDetails);

        ProductSpecificationCategory productspecificationID2 = ProductSpecificationRepo.findByCategoryName("Size & Fit");
        List<ProductSpecCateValue> sizefit = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID2.getSpecificationCategoryID(), productid);
        model.addAttribute("sizefit", sizefit);

        ProductSpecificationCategory productspecificationID3 = ProductSpecificationRepo.findByCategoryName("Material & Care");
        List<ProductSpecCateValue> materialcare = ProductSpecificationValueRepo.findBySpecificationAndProductId(productspecificationID3.getSpecificationCategoryID(), productid);
        model.addAttribute("materialcare", materialcare);

        List<ProductSpecCateValue> specifications = ProductSpecificationValueRepo.findByProductId(productid, productspecificationID.getSpecificationCategoryID(), productspecificationID2.getSpecificationCategoryID(), productspecificationID3.getSpecificationCategoryID());
        model.addAttribute("specifications", specifications);

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);

        model.addAttribute("SELECTION", new selectionSizeQuantity());
        model.addAttribute("productID", productid);

        renderingDetails(model, productid);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "productVarientDetails";
    }

    int pageSize = 4;

    @GetMapping("/showproducts/{id}/{currentpage}")
    String showProductsPage(@PathVariable int id,
            @PathVariable int currentpage,
            Model model,
            Principal principal) {

        List<ProductCategoryMapping> totalproducts = ProductCategoryMappingRepo.findByCategoryId(id);
        int totalProductsLength = totalproducts.size();

        int start = (currentpage - 1) * pageSize;
        List<ProductCategoryMapping> products = ProductCategoryMappingRepo.findByCategoryIdWithLimitOffset(id, pageSize, start);

//        List<Products> products = ProductRepo.findProductsByLimits(start,pageSize);
//        int [] productids = generateProductIDS(products);
//        List<ProductCategoryMapping> mappedProducts = ProductCategoryMappingRepo.findMappedProducts(productids,id);
        int[] ids = generateMappingProductIDS(products);

//        List<ProductVarient> varientproductsids = ProductVarientRepo.findProductVarientsFinal(ids);
//        int[] varientids = generateVarientIDS(varientproductsids);
        renderingDetails(model, id);

        List<Products> finalproducts = ProductRepo.findProducts(ids);
        model.addAttribute("products", finalproducts);
        model.addAttribute("productslength", finalproducts.size());

        double totalPages = (double) totalProductsLength / pageSize;
        int finalPages = (int) Math.ceil(totalPages);

        int[] PagesButtons = new int[finalPages];
        int count = 1;
        for (int i = 0; i < PagesButtons.length; i++) {
            PagesButtons[i] = count;
            count++;
        }
        model.addAttribute("PagesButtons", PagesButtons);
        model.addAttribute("currentpage", currentpage);
        model.addAttribute("totalpages", PagesButtons.length);
        model.addAttribute("id", id);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

//        List<Products> products = ProductRepo.findProducts(ids);
//        model.addAttribute("products", products);
//        List<ProductVarient> allproductvarients = ProductVarientRepo.findProductVarients(varientids);
//        model.addAttribute("productvarients", allproductvarients);
        return "showProducts";
    }

    String output = "";
//    --------------------------------------------------------------------------

    private String categoryRender() {
        List<Category> categories = CategoryRepo.findAll();

        output = "";
        for (int i = 0; i < categories.size(); i++) {
            Category mainobj = categories.get(i);
            if (mainobj.getParentid() == 0) {
                output += "<li class=\"nav-item dropdown\">"
                        + "<a class=\"nav-link dropdown-toggle\" href=\"#\" role=\"button\" data-bs-toggle=\"dropdown\" aria-expanded=\"false\">"
                        + mainobj.getCategoryName()
                        + "</a>"
                        + "<div class=\"dropdown-menu w-1000\">";
                recursivecategory(mainobj.getCategoryID(), categories);
                output += "</div>";
                output += "</li>";
            }
        }
        return output;
    }

    private void recursivecategory(int categoryID, List<Category> categories) {

        output += "<ul>";
        for (int i = 0; i < categories.size(); i++) {
            Category mainobj = categories.get(i);
            if (mainobj.getParentid() == categoryID) {
                output += "<li><a href=\"/showproducts/"
                        + mainobj.getCategoryID()
                        + "/"
                        + 1
                        + "\">"
                        + mainobj.getCategoryName()
                        + "</a>";
                recursivecategory(mainobj.getCategoryID(), categories);
                output += "</li>";
            }
        }
        output += "</ul>";

    }

    private void renderingDetails(Model model, int id) {
        output = categoryRender();
        model.addAttribute("parentcategories", output);

        List<Color> colors = ColorRepo.findAll();
        model.addAttribute("colors", colors);

        ArrayList<String> lowerCaseColors = new ArrayList<String>();
        for (int i = 0; i < colors.size(); i++) {
            Color singlecolor = colors.get(i);
            lowerCaseColors.add(singlecolor.getColor().toLowerCase());
        }
        model.addAttribute("lowerCaseColors", lowerCaseColors);

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);

        List<Brand> brands = BrandRepo.findAll();
        model.addAttribute("brands", brands);

        model.addAttribute("categoryID", id);
        model.addAttribute("FILTER", new DoFilter());
    }

    private int[] generateProductIDS(List<Products> products) {
        int[] ids = new int[20];
        int temp = 0;
        for (int i = 0; i < products.size(); i++) {
            Products singleProduct = products.get(i);
            ids[temp] = singleProduct.getProductID();
            temp++;
        }

        return ids;
    }

    private int[] generateMappingProductIDS(List<ProductCategoryMapping> mappedproducts) {

        int[] ids = new int[20];
        int temp = 0;
        for (int i = 0; i < mappedproducts.size(); i++) {
            ProductCategoryMapping singleProduct = mappedproducts.get(i);
            ids[temp] = singleProduct.getProductID().getProductID();
            temp++;
        }

        return ids;
    }

    private int[] generateVarientProductIDS(List<ProductVarient> varientproducts) {

        int[] ids = new int[20];
        int temp = 0;
        for (int i = 0; i < varientproducts.size(); i++) {
            ProductVarient singleProduct = varientproducts.get(i);
            ids[temp] = singleProduct.getProductID().getProductID();
            temp++;
        }

        return ids;
    }

    private int[] generateVarientIDS(List<ProductVarient> varientproducts) {

        int[] ids = new int[20];
        int temp = 0;
        for (int i = 0; i < varientproducts.size(); i++) {
            ProductVarient singleProduct = varientproducts.get(i);
            ids[temp] = singleProduct.getProductVarientID();
            temp++;
        }

        return ids;
    }

    private boolean checkLoginRequired(Principal principal) {
        boolean status = true;
        if (principal == null) {
            status = false;
        }

        return status;
    }

    private Configurations configurationsRender() {
        Configurations config = ConfigurationsRepo.findById(1).orElse(null);
        return config;
    }

//   ---------------------------------------------------------------------------
    private void storedImage(MultipartFile file) throws IOException {
        StringBuilder fileNames = new StringBuilder();
        Path fileNameAndPath = Paths.get(UPLOAD_DIRECTORY, file.getOriginalFilename());
        fileNames.append(file.getOriginalFilename());
        Files.write(fileNameAndPath, file.getBytes());
    }

//   --------------------------------------------------------------------------- 
    @GetMapping("/userlogin")
    String userLoginPage(Model model, Principal principal) {
        model.addAttribute("title", "Floreza");

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "userLogin";
    }

//    --------------------------------------------------------------------------
    @GetMapping("/usersignup")
    String userSignupPage(Model model, Principal principal) {
        model.addAttribute("title", "Floreza");
        model.addAttribute("user", new UserRegister());
        List<UserRole> roles = UserRoleRepo.findAll();
        System.out.println(roles);
        model.addAttribute("allroles", roles);

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "userSignup";
    }

    //Handler for registering user
    @PostMapping("/usersignup")
    String RegisterUser(@Valid @ModelAttribute("user") UserRegister user,
            BindingResult result,
            @RequestParam("file") MultipartFile file,
            Model model,
            Principal principal) {

        try {

            output = categoryRender();
            model.addAttribute("parentcategories", output);

            boolean status = checkLoginRequired(principal);
            model.addAttribute("loginrequired", status);

            Configurations config = configurationsRender();
            model.addAttribute("configurations", config);

            if (!user.getPassword().equals(user.getConfirmpassword())) {
                System.out.println("Passwords must be match");
                model.addAttribute("messagecontent", "Passwords must be match");
                model.addAttribute("messagetype", "alert-danger");

                List<UserRole> roles = UserRoleRepo.findAll();
                model.addAttribute("allroles", roles);

                return "userSignup";
            } else if (result.hasErrors()) {
                model.addAttribute("user", user);

                List<UserRole> roles = UserRoleRepo.findAll();
                model.addAttribute("allroles", roles);

                return "userSignup";
            } else {
                storedImage(file);
                User finduser = UserRepo.findByEmail(user.getEmail());
                if (finduser == null) {
                    user.setPassword(passwordEncoder.encode(user.getPassword()));

                    User u = new User();
                    u.setEmail(user.getEmail());
                    u.setFirstname(user.getFirstname());
                    u.setLastname(user.getLastname());
                    u.setMobile(user.getMobile());
                    u.setPassword(user.getPassword());
                    u.setStatus("Active");
                    u.setRole(user.getRole());
                    u.setPhoto(file.getOriginalFilename());

                    User UserResult = UserRepo.save(u);
                    System.out.println("User object after save" + UserResult);

                    UserRole roleid = UserRoleRepo.findById(UserResult.getRole()).orElse(null);
                    UserRoleMapping urmObject = new UserRoleMapping(UserResult, roleid);
                    UserRoleMapping MappingResult = UserRoleMappingRepo.save(urmObject);
                    System.out.println("UserRoleMapping object after save" + MappingResult);

                    model.addAttribute("user", new UserRegister());
                    model.addAttribute("messagecontent", "Successfully Registred");
                    model.addAttribute("messagetype", "alert-success");

                    List<UserRole> roles = UserRoleRepo.findAll();
                    model.addAttribute("allroles", roles);
                } else {
                    model.addAttribute("user", user);

                    List<UserRole> roles = UserRoleRepo.findAll();
                    model.addAttribute("allroles", roles);

                    model.addAttribute("messagecontent", "Already Registred with this email");
                    model.addAttribute("messagetype", "alert-danger");
                }
                return "userSignup";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("user", user);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "userSignup";
        }
    }

//    --------------------------------------------------------------------------
    //Handler for Filtering
    @PostMapping("/doFilter")
    String DoFilter(@Valid @ModelAttribute("FILTER") DoFilter filter,
            BindingResult result,
            @RequestParam("categoryID") int categoryID,
            Model model,
            Principal principal) {

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        try {
            boolean status = checkLoginRequired(principal);
            model.addAttribute("loginrequired", status);
            
            System.out.println("BRAND ID IS " + filter.getBrandID());
            System.out.println("COLOR ID IS " + filter.getColorID());
            System.out.println("SIZE ID IS " + filter.getSizeID());
            System.out.println("CATEGORY ID IS " + categoryID);
            int[] ids;
            int[] ids2;
            int[] ids3;
            int[] productids;

            if (filter.getBrandID() == 0) {
                List<Products> products = ProductRepo.findAll();
                ids = generateProductIDS(products);
            } else {
                List<Products> products = ProductRepo.findByBrandId(filter.getBrandID());
                ids = generateProductIDS(products);
                for (int i = 0; i < ids.length; i++) {
                    System.out.println("ids: " + ids[i]);
                }

            }

            List<ProductCategoryMapping> mappedproducts = ProductCategoryMappingRepo.findMappedProducts(ids, categoryID);
            ids2 = generateMappingProductIDS(mappedproducts);

            for (int i = 0; i < ids2.length; i++) {
                System.out.println("ids2: " + ids2[i]);
            }

            if (filter.getColorID() == 0 && filter.getSizeID() == 0) {
                productids = ids2;
            } else {
                List<ProductVarient> varientproducts = ProductVarientRepo.findByProductColorSizeId(filter.getColorID(), filter.getSizeID());
                if (varientproducts.isEmpty()) {
                    productids = ids2;
                } else {
                    ids3 = generateVarientProductIDS(varientproducts);
                    List<ProductCategoryMapping> newmappedproducts = ProductCategoryMappingRepo.findMappedProducts(ids3, categoryID);
                    if (newmappedproducts.isEmpty()) {
                        productids = ids2;

                        System.out.println("Length of varient products " + varientproducts.size());
                        for (int i = 0; i < ids3.length; i++) {
                            System.out.println("ids3: " + ids3[i]);
                        }
                    } else {
                        ids3 = generateMappingProductIDS(newmappedproducts);
                        System.out.println("Length of varient mapped products " + newmappedproducts.size());
                        int length1 = ids2.length;
                        int length2 = ids3.length;
                        productids = new int[length1 + length2];

                        System.arraycopy(ids2, 0, productids, 0, length1);
                        System.arraycopy(ids3, 0, productids, length1, length2);

                        for (int i = 0; i < ids3.length; i++) {
                            System.out.println("ids3: " + ids3[i]);
                        }
                    }
                }

            }

            if (filter.getBrandID() != 0) {
                List<Products> finalproducts = ProductRepo.findByProductBrandId(productids, filter.getBrandID());
                productids = generateProductIDS(finalproducts);
            }

            for (int i = 0; i < productids.length; i++) {
                System.out.println("productids: " + productids[i]);
            }

            List<ProductVarient> varientproductsids = ProductVarientRepo.findProductVarientsFinal(productids);
            int[] varientids = generateVarientIDS(varientproductsids);

            renderingDetails(model, categoryID);

            List<Products> allproducts = ProductRepo.findProducts(productids);
            System.out.println("All Products:" + allproducts);

            List<ProductVarient> allproductvarients = ProductVarientRepo.findProductVarients(varientids);
            System.out.println("All Product Varients:" + allproductvarients);

            model.addAttribute("products", allproducts);
            model.addAttribute("productvarients", allproductvarients);
            model.addAttribute("productslength", allproducts.size());

            model.addAttribute("FILTER", filter);

            return "showProducts";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("FILTER", filter);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "showProducts";
        }
    }

//    --------------------------------------------------------------------------
}
