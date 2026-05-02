package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.RequestModel.ChangePassword;
import com.example.Shopify.demo.RequestModel.UserRegister;
import com.example.Shopify.demo.RequestModel.selectionSizeQuantity;
import static com.example.Shopify.demo.controllers.AdminController.UPLOAD_DIRECTORY;
import com.example.Shopify.demo.models.Category;
import com.example.Shopify.demo.models.Configurations;
import com.example.Shopify.demo.models.Orders;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.Size;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserCart;
import com.example.Shopify.demo.models.UserDetails;
import com.example.Shopify.demo.models.UserRole;
import com.example.Shopify.demo.models.UserWishlist;
import com.example.Shopify.demo.repositories.CategoryRepository;
import com.example.Shopify.demo.repositories.ConfigurationsRepository;
import com.example.Shopify.demo.repositories.OrderDetailsRepository;
import com.example.Shopify.demo.repositories.OrdersRepository;
import com.example.Shopify.demo.repositories.ProductRepository;
import com.example.Shopify.demo.repositories.SizeRepository;
import com.example.Shopify.demo.repositories.UserCartRepository;
import com.example.Shopify.demo.repositories.UserDetailsRepository;
import com.example.Shopify.demo.repositories.UserRepository;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import com.example.Shopify.demo.repositories.UserWishlistRepository;
import jakarta.validation.Valid;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserRepository UserRepo;

    @Autowired
    UserWishlistRepository UserWishlistRepo;

    @Autowired
    UserRoleRepository UserRoleRepo;

    @Autowired
    CategoryRepository CategoryRepo;

    @Autowired
    ProductRepository ProductRepo;

    @Autowired
    SizeRepository SizeRepo;

    @Autowired
    UserCartRepository UserCartRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    OrderDetailsRepository OrderDetailsRepo;

    @Autowired
    OrdersRepository OrdersRepo;

    @Autowired
    ConfigurationsRepository ConfigurationsRepo;
    
    @Autowired
    UserDetailsRepository UserDetailsRepo;

    @GetMapping("/userhome")
    String userHomePage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("name", userinfo.getFirstname());

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        List<Products> products = ProductRepo.findAll();
        model.addAttribute("products", products);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userHome";
    }

    @GetMapping("/userprofile")
    String userProfilePage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userProfile";
    }

    @GetMapping("/userorders")
    String userOrderPage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        List<Orders> orders = OrdersRepo.findByUserID(userinfo.getUserID());
        model.addAttribute("orders", orders);
        model.addAttribute("orderslength", orders.size());

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userOrders";
    }

    @GetMapping("/userwishlist")
    String userWishlistPage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        List<UserWishlist> wishlistProducts = UserWishlistRepo.findByUserID(userinfo.getUserID());
        model.addAttribute("wishlistproducts", wishlistProducts);
        model.addAttribute("wishlistlength", wishlistProducts.size());

        List<Size> sizes = SizeRepo.findAll();
        model.addAttribute("sizes", sizes);

        model.addAttribute("SELECTION", new selectionSizeQuantity());

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userWishlist";
    }
    
    @GetMapping("/useraddress")
    String userAddressPage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        List<UserDetails> addresses = UserDetailsRepo.findByUserID(userinfo.getUserID());
        model.addAttribute("addresses", addresses);
        model.addAttribute("addresslength", addresses.size());

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userAddress";
    }

    @GetMapping("/usercart")
    String userCartPage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        List<UserCart> cartProducts = UserCartRepo.findByUserID(userinfo.getUserID());
        model.addAttribute("cartproducts", cartProducts);
        model.addAttribute("cartproductslength", cartProducts.size());

        int totalitems = 0;
        long totalprice = 0;
        for (int i = 0; i < cartProducts.size(); i++) {
            totalitems = totalitems + cartProducts.get(i).getQuantity();
            totalprice = totalprice + cartProducts.get(i).getProductID().getOfferPrice() * cartProducts.get(i).getQuantity();
        }

        model.addAttribute("totalitems", totalitems);
        model.addAttribute("totalprice", totalprice);

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        model.addAttribute("userdetails", new UserDetails());

        return "User/userCart";
    }

    @GetMapping("/userchangepassword")
    String userChangePasswordPage(Model model, Principal principal) {

        String username = principal.getName();

        //Get user data from unique username
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        List<UserWishlist> wishlistProducts = UserWishlistRepo.findByUserID(userinfo.getUserID());
        model.addAttribute("wishlistproducts", wishlistProducts);
        model.addAttribute("wishlistlength", wishlistProducts.size());

        output = categoryRender();
        model.addAttribute("parentcategories", output);

        boolean status = checkLoginRequired(principal);
        model.addAttribute("loginrequired", status);

        model.addAttribute("changepassword", new ChangePassword());

        Configurations config = configurationsRender();
        model.addAttribute("configurations", config);

        return "User/userChangePassword";
    }

    @PostMapping("/userchangepassword")
    String changePassword(@Valid @ModelAttribute("changepassword") ChangePassword changepassword,
            BindingResult result,
            Model model,
            Principal principal) {

        try {
            String username = principal.getName();

            User userinfo = UserRepo.findByEmail(username);
            model.addAttribute("userinfo", userinfo);

            output = categoryRender();
            model.addAttribute("parentcategories", output);

            boolean status = checkLoginRequired(principal);
            model.addAttribute("loginrequired", status);

            Configurations config = configurationsRender();
            model.addAttribute("configurations", config);

            if (!changepassword.getNewpassword().equals(changepassword.getConfirmnewpassword())) {
                System.out.println("Passwords must be match");
                model.addAttribute("messagecontent", "Passwords must be match");
                model.addAttribute("messagetype", "alert-danger");

                return "User/userChangePassword";
            } else if (result.hasErrors()) {
                model.addAttribute("changepassword", changepassword);
                return "User/userChangePassword";
            } else {
                User finduser = UserRepo.findById(userinfo.getUserID()).orElse(null);
                if (finduser != null) {
                    changepassword.setNewpassword(passwordEncoder.encode(changepassword.getNewpassword()));

                    finduser.setPassword(changepassword.getNewpassword());

                    User UserResult = UserRepo.save(finduser);
                    System.out.println("User object after change password" + UserResult);

                    model.addAttribute("changepassword", new ChangePassword());
                    model.addAttribute("messagecontent", "Password Changed Successfully");
                    model.addAttribute("messagetype", "alert-success");

                }
                return "User/userChangePassword";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("changepassword", changepassword);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "User/userChangePassword";
        }
    }

    @PostMapping("/changeprofilephoto")
    String changeProfilePhoto(@RequestParam("file") MultipartFile file,
            Model model,
            Principal principal) {

        try {

            String username = principal.getName();

            User userinfo = UserRepo.findByEmail(username);
            model.addAttribute("userinfo", userinfo);

            output = categoryRender();
            model.addAttribute("parentcategories", output);

            boolean status = checkLoginRequired(principal);
            model.addAttribute("loginrequired", status);

            Configurations config = configurationsRender();
            model.addAttribute("configurations", config);

            if (file == null) {
                model.addAttribute("messagecontent", "Please choose Image");
                model.addAttribute("messagetype", "alert-danger");

                return "User/userProfile";
            } else {
                storedImage(file);
                User finduser = UserRepo.findById(userinfo.getUserID()).orElse(null);
                if (finduser != null) {
                    finduser.setPhoto(file.getOriginalFilename());

                    User UserResult = UserRepo.save(finduser);
                    System.out.println("User object after change profile photo" + UserResult);

                    model.addAttribute("userinfo", userinfo);
                }
                return "User/userProfile";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "User/userProfile";
        }
    }

    @PostMapping("/userchangeprofile")
    String changeProfile(@Valid @ModelAttribute("userinfo") UserRegister user,
            BindingResult result,
            Model model,
            Principal principal) {

        try {

            String username = principal.getName();

            User userinfo = UserRepo.findByEmail(username);
            model.addAttribute("userinfo", userinfo);

            output = categoryRender();
            model.addAttribute("parentcategories", output);

            boolean status = checkLoginRequired(principal);
            model.addAttribute("loginrequired", status);

            Configurations config = configurationsRender();
            model.addAttribute("configurations", config);

            User finduser = UserRepo.findById(userinfo.getUserID()).orElse(null);
            if (finduser != null) {

                finduser.setFirstname(user.getFirstname());
                finduser.setLastname(user.getLastname());
                finduser.setMobile(user.getMobile());
                finduser.setPhoto(userinfo.getPhoto());

                User UserResult = UserRepo.save(finduser);
                System.out.println("User object after change profile details" + UserResult);

                model.addAttribute("messagecontent", "Profile Updated Successfully");
                model.addAttribute("messagetype", "alert-success");
            }
            return "User/userProfile";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("userinfo", user);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "User/userProfile";
        }
    }

//------------------------------------------------------------------------------
    String output = "";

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

//    --------------------------------------------------------------------------
    private void storedImage(MultipartFile file) throws IOException {
        StringBuilder fileNames = new StringBuilder();
        Path fileNameAndPath = Paths.get(UPLOAD_DIRECTORY, file.getOriginalFilename());
        fileNames.append(file.getOriginalFilename());
        Files.write(fileNameAndPath, file.getBytes());
    }

    //Handler for Selection
    @PostMapping("/selection")
    String Selection(@Valid @ModelAttribute("SELECTION") selectionSizeQuantity selection,
            BindingResult result,
            @RequestParam("productID") Products productID,
            Model model, Principal principal) {

        String username = principal.getName();
        User userinfo = UserRepo.findByEmail(username);
        model.addAttribute("userinfo", userinfo);

        try {
            if (result.hasErrors()) {
                model.addAttribute("SELECTION", selection);
                return "productDetails";
            } else {
                System.out.println("SIZE ID " + selection.getSizeID());
                System.out.println("Quantity " + selection.getQuantity());
                System.out.println("PRODUCT ID " + productID);

                UserCart finditem = UserCartRepo.findByUserProductID(userinfo.getUserID(), productID.getProductID());
                System.out.println("Find Item " + finditem);
                if (finditem == null) {
                    UserCart usercart = new UserCart();
                    usercart.setProductID(productID);
                    usercart.setUserID(userinfo);
                    usercart.setSizeID(selection.getSizeID());
                    usercart.setQuantity(selection.getQuantity());

                    UserCart CartResult = UserCartRepo.save(usercart);
                } else {
                    finditem.setProductID(productID);
                    finditem.setUserID(userinfo);
                    finditem.setSizeID(selection.getSizeID());
                    finditem.setQuantity(selection.getQuantity());

                    UserCart updateCartResult = UserCartRepo.save(finditem);
                }

                return "redirect:usercart";
            }
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("SELECTION", selection);
            model.addAttribute("messagecontent", e.getMessage());
            model.addAttribute("messagetype", "alert-danger");
            return "productDetails";
        }
    }

    //Handler for Delete Cart Item
    @PostMapping("/deletecartitem/{id}")
    String DeleteCartItem(@PathVariable int id, Model model) {

        UserCartRepo.deleteByCartId(id);
        return "redirect:/user/usercart";
    }
}
