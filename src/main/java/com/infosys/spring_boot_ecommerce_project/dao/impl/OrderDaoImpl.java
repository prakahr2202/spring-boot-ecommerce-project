package com.infosys.spring_boot_ecommerce_project.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.OrderDao;
import com.infosys.spring_boot_ecommerce_project.entity.Order;
import com.infosys.spring_boot_ecommerce_project.repository.OrderRepository;
@Service
public class OrderDaoImpl implements OrderDao{
     
	@Autowired
	private OrderRepository orderRepository;
	@Override
	public Order saveSingleProduct(Order order) {
		
		return orderRepository.save(order);
	}

}
