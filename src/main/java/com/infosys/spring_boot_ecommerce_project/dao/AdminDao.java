package com.infosys.spring_boot_ecommerce_project.dao;

import com.infosys.spring_boot_ecommerce_project.entity.Admin;
import com.infosys.spring_boot_ecommerce_project.entity.Product;

public interface AdminDao {
public Product updateProduct(Product product);

public Admin getAdminByEmail(String adminEmail);
}
