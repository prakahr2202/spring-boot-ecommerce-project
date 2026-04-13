package com.infosys.spring_boot_ecommerce_project.password;

import java.util.Base64;

public class PasswordUtil {
	
	//this method to encode user password  
	
	public static String encodePassword(String password) {
		
		    return new String(Base64.getEncoder().encode(password.getBytes()));
	}
	
	//for decoding password 
     public static String decodePassword(String encodedPassword) {
    
    	 return new String(Base64.getDecoder().decode(encodedPassword.getBytes()));
       }
}
