package com.infosys.spring_boot_ecommerce_project.dao;

import com.infosys.spring_boot_ecommerce_project.entity.Order;

public interface OrderDao {
  
	public Order saveSingleProduct(Order order);
}
