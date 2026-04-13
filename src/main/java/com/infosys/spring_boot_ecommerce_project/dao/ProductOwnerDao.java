package com.infosys.spring_boot_ecommerce_project.dao;

import java.util.List;

import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;

public interface ProductOwnerDao {

	
	public ProductOwner saveProductOwnerDao(ProductOwner productOwner);

	public ProductOwner getProductOwnerByEmailDao(String productOwnerEmail);
	
	public ProductOwner getProductOwnerByIdDao(int productOwnerId);
	
	public List<ProductOwner> getAllProductOwnerDao();

  
	 
	





}
