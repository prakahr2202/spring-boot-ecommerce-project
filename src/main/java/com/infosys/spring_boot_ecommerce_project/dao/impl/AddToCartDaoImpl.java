package com.infosys.spring_boot_ecommerce_project.dao.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.infosys.spring_boot_ecommerce_project.dao.AddToCartDao;

import com.infosys.spring_boot_ecommerce_project.entity.AddToCart;
import com.infosys.spring_boot_ecommerce_project.entity.CartItem;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.entity.User;
import com.infosys.spring_boot_ecommerce_project.repository.AddToCartRepository;
import com.infosys.spring_boot_ecommerce_project.repository.CartItemRepository;
import com.infosys.spring_boot_ecommerce_project.repository.ProductRepository;
@Service
public class AddToCartDaoImpl implements AddToCartDao{
@Autowired
	private ProductRepository productRepository;
@Autowired
   private AddToCartRepository addToCartRepository;

@Autowired
private CartItemRepository cartItemRepository;
	
	@Override
	public AddToCart addProductToCart(User user, int productId, int quantity) {
		Product product=productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
		
		AddToCart cart=addToCartRepository.findByUser(user).orElseGet(() -> {
            AddToCart newCart = new AddToCart();
            newCart.setUser(user);
            return addToCartRepository.save(newCart);
        });
		
		  // check if this product is already in the cart
        Optional<CartItem> existingCartItem = cart.getItems()
                .stream()
                .filter(item -> item.getProduct().getId() == productId)
                .findFirst();
        
        if (existingCartItem.isPresent()) {
            // increase quantity if product already exists
            CartItem item = existingCartItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            // create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(quantity);
            cartItemRepository.save(cartItem);

            cart.getItems().add(cartItem);
        }

        return addToCartRepository.save(cart);
	}

	@Override
	public AddToCart getCartByUser(User user) {
	return	addToCartRepository.findByUser(user).orElseGet(() -> {
        AddToCart newCart = new AddToCart();
        newCart.setUser(user);
        return addToCartRepository.save(newCart);
    });
		
	}

	@Override
	public boolean updateProductQuantity(User user, int productId, int quantity) {
		   AddToCart cart = getCartByUser(user);
		    if (cart == null || cart.getItems().isEmpty()) {
		        return false;
		    }

		    for (CartItem item : cart.getItems()) {
		        if (item.getProduct().getId() == productId) {
		            if (quantity <= 0) {
		                // remove the item if qty <= 0
		                cart.getItems().remove(item);
		            } else {
		                item.setQuantity(quantity);
		            }
		            addToCartRepository.save(cart); // or cartRepository.save(cart)
		            return true;
		        }
		    }
		    return false;
	}

	@Override
	public boolean removeProductFromCart(User user, int productId) {
		 AddToCart cart = getCartByUser(user);
		    if (cart == null || cart.getItems().isEmpty()) {
		        return false;
		    }

		    boolean removed = cart.getItems().removeIf(item -> item.getProduct().getId() == productId);

		    if (removed) {
		        // Save updated cart (depends if you’re using JPA repository or custom persistence)
		        addToCartRepository.save(cart); // or cartRepository.save(cart)
		    }

		    return removed;
	}

	@Override
	public void clearCart(User user) {
		   AddToCart cart = getCartByUser(user);
		    if (cart != null) {
		        cart.getItems().clear();
		        addToCartRepository.save(cart); // persist changes
		    }
		
	}
  

}
