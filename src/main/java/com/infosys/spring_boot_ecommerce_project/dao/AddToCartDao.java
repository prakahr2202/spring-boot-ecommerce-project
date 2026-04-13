package com.infosys.spring_boot_ecommerce_project.dao;

import com.infosys.spring_boot_ecommerce_project.entity.AddToCart;
import com.infosys.spring_boot_ecommerce_project.entity.User;

public interface AddToCartDao {
	public AddToCart addProductToCart(User user, int productId, int quantity);
	
	public AddToCart getCartByUser(User user);
	public boolean updateProductQuantity(User user, int productId, int quantity);

	public boolean removeProductFromCart(User user, int productId);
	public void clearCart(User user);
	
}
