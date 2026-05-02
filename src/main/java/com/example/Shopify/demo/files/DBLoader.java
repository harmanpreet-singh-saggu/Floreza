package com.example.Shopify.demo.files;

import jakarta.servlet.http.HttpServlet;

import java.sql.*;


public class DBLoader extends HttpServlet {

   public static ResultSet executeSQL(String sql) throws Exception
   {
            //////  ##CODE  ///////    
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Driver loading done");
            
            Connection conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3307/study_zone", "root", "system");
            System.out.println("Connection done");
            
            Statement stmt = conn.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            System.out.println("Statement done");
            
            ResultSet rs = stmt.executeQuery(sql);
            System.out.println("ResultSet Created");   
            
            return rs;
            
            /////// ##Code ENDS Here ///////
   }
}
