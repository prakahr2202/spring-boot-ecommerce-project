package com.infosys.spring_boot_ecommerce_project.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class User extends BaseEntity{
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
	@JsonIgnore 
	private List<Order> orders;
	 @OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	 @JsonIgnore 
	private AddToCart addToCart;
	public List<Order> getOrders() {
		return orders;
	}

	public void setOrders(List<Order> orders) {
		this.orders = orders;
	}

	public AddToCart getAddToCart() {
		return addToCart;
	}

	public void setAddToCart(AddToCart addToCart) {
		this.addToCart = addToCart;
	}
	
	
}
