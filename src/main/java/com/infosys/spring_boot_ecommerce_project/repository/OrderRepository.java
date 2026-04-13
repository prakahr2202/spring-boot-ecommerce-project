package com.infosys.spring_boot_ecommerce_project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_ecommerce_project.entity.Order;
@Repository
public interface OrderRepository extends JpaRepository<Order, Integer>{

}
