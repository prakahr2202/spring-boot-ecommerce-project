package com.infosys.spring_boot_ecommerce_project.exception;

public class EmailAlreadyExistsException extends RuntimeException{
	  public EmailAlreadyExistsException(String message) {
	        super(message);
	    }
}
