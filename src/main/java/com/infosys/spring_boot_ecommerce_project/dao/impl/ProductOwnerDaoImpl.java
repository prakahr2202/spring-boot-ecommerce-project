package com.infosys.spring_boot_ecommerce_project.dao.impl;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.ProductOwnerDao;
import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;
import com.infosys.spring_boot_ecommerce_project.exception.EmailAlreadyExistsException;
import com.infosys.spring_boot_ecommerce_project.repository.ProductOwnerRepository;
@Service
public class ProductOwnerDaoImpl implements ProductOwnerDao{
	@Autowired
	private ProductOwnerRepository productOwnerRepository;

	@Override
	public ProductOwner saveProductOwnerDao(ProductOwner productOwner) {
		if(productOwnerRepository.existsByEmail(productOwner.getEmail())) {
			  throw new EmailAlreadyExistsException("Email already exists: " + productOwner.getEmail());
		}
		return productOwnerRepository.save(productOwner);
	}

	@Override
	public ProductOwner getProductOwnerByEmailDao(String productOwnerEmail) {

		return productOwnerRepository.findByEmail(productOwnerEmail).orElseThrow(()->new RuntimeException("give email not found of product owner"));
	}

	@Override
	public ProductOwner getProductOwnerByIdDao(int productOwnerId) {
		
		return productOwnerRepository.findById(productOwnerId).orElseThrow(()->new RuntimeException("given product owner id not found-"+productOwnerId));
	}

	@Override
	public List<ProductOwner> getAllProductOwnerDao() {
		
		return productOwnerRepository.findAll();
	}

}
