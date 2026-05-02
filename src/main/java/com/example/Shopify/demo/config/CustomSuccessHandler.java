package com.example.Shopify.demo.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collection;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.DefaultRedirectStrategy;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {

        String redirectUrl = null;
        String header = request.getHeader("Referer");
        System.out.println("Header is "+header);
        String querystring = "";
        if(header.length()>40)
        {
            querystring = header.substring(42);
        }
        
        System.out.println("Query String: " + querystring);

//        String authorities = authentication.getName();
//        System.out.println("Authorities" + authorities);
//        System.out.println(authentication.getAuthorities());
//        if (authorities.equals("admin@gmail.com")) 
//        {
//            redirectUrl = "/admin/admindashboard";
//        }
//        else 
//        {
//            redirectUrl = "/";
//        }
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        System.out.println("Authorities" + authorities);

        for (GrantedAuthority grantedAuthority : authorities) {
            if (grantedAuthority.getAuthority().equals("User")) {
                if(querystring==null)
                {
                    redirectUrl = "/";
                    break;
                }
                else
                {
                    redirectUrl = querystring;
                    break;
                }
                
            } else if (grantedAuthority.getAuthority().equals("ADMIN")) {
                redirectUrl = "/admin/admindashboard";
                break;
            }
        }
//        if (redirectUrl == null) {
//            throw new IllegalStateException();
//        }
        new DefaultRedirectStrategy().sendRedirect(request, response, redirectUrl);
    }
}
