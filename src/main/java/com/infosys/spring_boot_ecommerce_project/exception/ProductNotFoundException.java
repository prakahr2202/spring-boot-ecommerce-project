package com.infosys.spring_boot_ecommerce_project.exception;

public class ProductNotFoundException extends Exception{
	public ProductNotFoundException(String msg) {
		super(msg);
	}

}
