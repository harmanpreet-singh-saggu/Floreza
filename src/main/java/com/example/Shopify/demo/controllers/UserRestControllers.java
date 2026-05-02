/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.Shopify.demo.controllers;

import com.example.Shopify.demo.models.Configurations;
import com.example.Shopify.demo.models.OrderDetails;
import com.example.Shopify.demo.models.Orders;
import com.example.Shopify.demo.models.Pincodes;
import com.example.Shopify.demo.models.Products;
import com.example.Shopify.demo.models.User;
import com.example.Shopify.demo.models.UserCart;
import com.example.Shopify.demo.models.UserDetails;
import com.example.Shopify.demo.models.UserRole;
import com.example.Shopify.demo.models.UserWishlist;
import com.example.Shopify.demo.repositories.ConfigurationsRepository;
import com.example.Shopify.demo.repositories.OrderDetailsRepository;
import com.example.Shopify.demo.repositories.OrdersRepository;
import com.example.Shopify.demo.repositories.PincodesRepository;
import com.example.Shopify.demo.repositories.ProductRepository;
import com.example.Shopify.demo.repositories.UserCartRepository;
import com.example.Shopify.demo.repositories.UserDetailsRepository;
import com.example.Shopify.demo.repositories.UserRepository;
import com.example.Shopify.demo.repositories.UserRoleRepository;
import com.example.Shopify.demo.repositories.UserWishlistRepository;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.io.FileOutputStream;
import static java.lang.Integer.parseInt;
import java.security.Principal;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/user")
public class UserRestControllers {

    // Depdency Injection
    @Autowired
    UserRepository UserRepo;

    @Autowired
    ProductRepository ProductRepo;

    @Autowired
    UserRoleRepository UserRoleRepo;

    @Autowired
    UserWishlistRepository UserWishlistRepo;

    @Autowired
    UserCartRepository UserCartRepo;

    @Autowired
    OrderDetailsRepository OrderDetailsRepo;

    @Autowired
    OrdersRepository OrdersRepo;

    @Autowired
    PincodesRepository PincodesRepo;

    @Autowired
    ConfigurationsRepository ConfigurationsRepo;
    
    @Autowired
    UserDetailsRepository UserDetailsRepo;

    @GetMapping("/getusers")
    List<User> allUsers() {
        return UserRepo.findAll();
    }

    @GetMapping("/getroles")
    List<UserRole> allRoles() {
        return UserRoleRepo.findAll();
    }

    @GetMapping("/addtowishlist")
    String addtowishlist(@RequestParam int productid,
            Principal principal, Model model) {

        String username = principal.getName();
        User userinfo = UserRepo.findByEmail(username);

        Products product = ProductRepo.findById(productid).orElse(null);
        System.out.println("Product id is " + product.getProductID());

        UserWishlist userwishlist = UserWishlistRepo.findByProductUserID(product.getProductID(), userinfo.getUserID());
        System.out.println(userwishlist);
        String status = "";
        if (userwishlist == null) {
            UserWishlist uw = new UserWishlist();

            uw.setProductID(product);
            uw.setUserID(userinfo);

            UserWishlistRepo.save(uw);
            status += "Added";
            return status;
        } else {
            status += "Already";
            return status;
        }
    }

    @GetMapping("/removefromwishlist")
    String removefromwishlist(@RequestParam int productid,
            Principal principal, Model model) {

        String username = principal.getName();
        User userinfo = UserRepo.findByEmail(username);

        Products product = ProductRepo.findById(productid).orElse(null);
        System.out.println("Product id is " + product.getProductID());

        UserWishlist userwishlist = UserWishlistRepo.findByProductUserID(product.getProductID(), userinfo.getUserID());
        System.out.println(userwishlist);
        String status = "";
        if (userwishlist != null) {
            UserWishlistRepo.deleteWishlist(userwishlist.getWishlistID());
            status += "Removed";
            return status;
        } else {
            status += "Notremoved";
            return status;
        }
    }

    @PostMapping("/increaseDecreaseQuantity")
    String increaseDecrease(@RequestParam int cartid,
            @RequestParam int quantity,
            Principal principal, Model model) {

        String username = principal.getName();
        User userinfo = UserRepo.findByEmail(username);

        UserCart finditem = UserCartRepo.findById(cartid).orElse(null);
        String status = "";
        if (finditem != null) {
            int price = finditem.getProductID().getOfferPrice();
            int newprice = price * quantity;
            finditem.setQuantity(quantity);

            UserCartRepo.save(finditem);

            int result = finditem.getProductID().getOfferPrice() * finditem.getQuantity();
            status += "Updated";
            return status;
        } else {
            status += "Not Found";
            return status;
        }
    }

    @PostMapping("/purchasedProducts")
    String purchaseProducts(@RequestParam String address,
            @RequestParam String city,
            @RequestParam String country,
            Principal principal, Model model) {

        String username = principal.getName();
        User userinfo = UserRepo.findByEmail(username);

        int totalamount = 0;
        int quantity = 0;

        List<UserCart> cartitems = UserCartRepo.findByUserID(userinfo.getUserID());
        for (int i = 0; i < cartitems.size(); i++) {
            totalamount = totalamount + cartitems.get(i).getProductID().getOfferPrice() * cartitems.get(i).getQuantity();
            quantity = quantity + cartitems.get(i).getQuantity();

            UserCartRepo.deleteByCartId(cartitems.get(i).getCartID());

            OrderDetails od = new OrderDetails();
            od.setProductID(cartitems.get(i).getProductID());
            OrderDetailsRepo.save(od);
        }

        String finalamount = String.valueOf(totalamount);
        String finalquantity = String.valueOf(quantity);
        String currentdate = java.time.LocalDate.now().toString();

        Orders o = new Orders();
        o.setUserID(userinfo);
        o.setTotalAmount(finalamount);
        o.setDate(currentdate);
        o.setOrderStatus("Pending");
        o.setPaymentStatus("Success");
        o.setQuantity(finalquantity);
        OrdersRepo.save(o);
        
        UserDetails ud = new UserDetails();
        ud.setAddress(address);
        ud.setCity(city);
        ud.setCountry(country);
        ud.setUserID(userinfo);
        UserDetailsRepo.save(ud);

        return "success";
    }

    @PostMapping("/pincodecharges")
    int pincodeCharges(@RequestParam int pincode,
            Model model) {

        Pincodes pin = PincodesRepo.findByPincode(pincode);
        Configurations config = ConfigurationsRepo.findById(1).orElse(null);
        int shippingCharges = config.getShippingCharges();
        if (pin != null) {
            shippingCharges = pin.getCharges();
        }

        return shippingCharges;
    }

    @PostMapping("/searchproduct")
    List<Products> searchProducts(@RequestParam String productsearch,
            Model model) {

        List<Products> searched = ProductRepo.searchProduct(productsearch);
        return searched;
    }
}
