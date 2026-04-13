package com.infosys.spring_boot_ecommerce_project.dao;


public interface EmailDao {
    
	
	 public void sendOrderConfirmation(String toEmail, String subject, String body);
}
