package com.infosys.spring_boot_ecommerce_project.dao.impl;


import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.infosys.spring_boot_ecommerce_project.dao.ProductDao;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.repository.ProductRepository;
@Service
public class ProductDaoImpl implements ProductDao{
@Autowired
private ProductRepository productRepository;
	@Override
	public Product saveProductDao(Product product) {
		return productRepository.save(product);
		
	}
	@Override
	public Product getProductByIdDao(int productId) {
		
		return productRepository.findById(productId).orElseThrow(()->new RuntimeException("product not found by id "+productId));
	}
	@Override
	public List<Product> getAllProduct() {
		
		return productRepository.findAll();
	}
	@Override
	public List<Product> getAllProductOfOwner(Integer ownerId) {
		
		return productRepository.findByOwnerId(ownerId);
	}
	@Override
	public boolean deleteProductById(int productId) {
		if(!productRepository.existsById(productId)) {
			return false;
		}else {
		 productRepository.deleteById(productId);
		 return true;
		}	}
	@Override
	public Product saveProductImageDao(Product product, MultipartFile imageFile) throws IOException {
	     product.setImageName(imageFile.getOriginalFilename());
	     product.setImageType(imageFile.getContentType());
	     product.setImageData(imageFile.getBytes());
		return productRepository.save(product);
	}
	@Override
	public List<Product> searchProducts(String keyword) {
		
		return productRepository.searchProducts(keyword);
	}

}
