package com.util;

import java.sql.DriverManager;
import java.sql.Connection;


public class DBUtility {
     private static DBUtility instance;
     private static final String URL="jdbc:mysql://localhost:3306/company";
     private static final String USERNAME="root";
     private static final String PASSWORD="L013945";
     
     
     private DBUtility() {
    	 
     }
     
     public static DBUtility getInstance() {
    	 if(instance==null) {
    		  instance = new DBUtility();
    		  
    	 }
    	 return instance;
     }
     
     public Connection getDBConnection() {
    	 Connection con=null;
    	 try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		con=DriverManager.getConnection(URL, USERNAME, PASSWORD);
    		  
    	 }catch(Exception e) {
    		  System.out.println("Driver Conneciton Lost"+ e);
    	 }
    	 return con;
     }
}
