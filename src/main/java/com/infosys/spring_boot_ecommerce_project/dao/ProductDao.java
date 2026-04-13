package com.infosys.spring_boot_ecommerce_project.dao;


import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.infosys.spring_boot_ecommerce_project.entity.Product;


public interface ProductDao {

	public Product saveProductDao(Product product);
	
	public Product getProductByIdDao(int productId);
	
	public List<Product> getAllProduct();
	
	public List<Product> getAllProductOfOwner(Integer ownerId);
	
	public boolean deleteProductById(int productId);

	public Product saveProductImageDao(Product product, MultipartFile imageFile) throws IOException;

	public List<Product> searchProducts(String keyword);
	
	
}
