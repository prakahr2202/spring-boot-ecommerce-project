package com.infosys.spring_boot_ecommerce_project.dao.impl;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.EmailDao;


import lombok.extern.slf4j.Slf4j;
@Service
@Slf4j
public class EmailDaoImpl implements EmailDao{
	@Autowired
    private JavaMailSender javaMailSender;

	@Override
	public void sendOrderConfirmation(String toEmail, String subject, String body) {
		
		  SimpleMailMessage message = new SimpleMailMessage();
	        message.setFrom("prakharsen2204@gmail.com");  // same as configured
	        message.setTo(toEmail);
	        message.setSubject(subject);
	        message.setText(body);

	        javaMailSender.send(message);
	}
	

}
