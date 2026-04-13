package com.infosys.spring_boot_ecommerce_project.repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.infosys.spring_boot_ecommerce_project.entity.AddToCart;
import com.infosys.spring_boot_ecommerce_project.entity.User;
@Repository
public interface AddToCartRepository extends JpaRepository<AddToCart, Integer>{
	// Find cart by user (one user -> one cart)
    Optional<AddToCart> findByUser(User user);
}
