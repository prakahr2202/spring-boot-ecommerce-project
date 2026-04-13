package com.infosys.spring_boot_ecommerce_project.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.AdminDao;
import com.infosys.spring_boot_ecommerce_project.dao.ProductDao;
import com.infosys.spring_boot_ecommerce_project.entity.Admin;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.repository.AdminRepository;
@Service
public class AdminDaoImpl implements AdminDao{
    @Autowired
	private ProductDao productDao;
    @Autowired
    private AdminRepository adminReposiotry;
	@Override
	public Product updateProduct(Product product) {
		 return productDao.saveProductDao(product);
		
	}
	@Override
	public Admin getAdminByEmail(String adminEmail) {
		
		return adminReposiotry.findByEmail(adminEmail);
	}

}
