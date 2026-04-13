package com.infosys.spring_boot_ecommerce_project.controller;



import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.AddToCartDao;

import com.infosys.spring_boot_ecommerce_project.dao.UserDao;
import com.infosys.spring_boot_ecommerce_project.entity.AddToCart;


import com.infosys.spring_boot_ecommerce_project.entity.User;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping(value="/cart")
public class AddToCartController {

	@Autowired
	private HttpSession httpSession;
	
	@Autowired
	private AddToCartDao addToCartDao;
	
	
	
	@Autowired
	private UserDao userDao;
    @PostMapping("/add/{productId}")
	 public ResponseEntity<?> addToCart(@PathVariable int productId,
             @RequestParam(defaultValue = "1") int quantity) {
		 String userSession = (String) httpSession.getAttribute("userloggedinsuccess");
		  if (userSession == null) {
	            return new ResponseEntity<>("Please login first", HttpStatus.UNAUTHORIZED);
	        }
		  User user = userDao.getUserByEmailDao(userSession);
		  
		  AddToCart updatedCart = addToCartDao.addProductToCart(user, productId, quantity);
		  return new ResponseEntity<>(updatedCart, HttpStatus.OK);
}
    @GetMapping("/myCart")
    public ResponseEntity<?> getMyCart() {
        String userEmail = (String) httpSession.getAttribute("userloggedinsuccess");
        if (userEmail == null) {
            return new ResponseEntity<>("Please login first", HttpStatus.UNAUTHORIZED);
        }

        User user = userDao.getUserByEmailDao(userEmail);
        AddToCart cart = addToCartDao.getCartByUser(user);

        if (cart == null || cart.getItems().isEmpty()) {
            return new ResponseEntity<>(List.of(), HttpStatus.OK); // empty list
        }

        // Convert cart items into simple DTOs
        List<Map<String, Object>> cartItems = cart.getItems().stream().map(item -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", item.getProduct().getId());
            map.put("name", item.getProduct().getName());
            map.put("description", item.getProduct().getDescription());
            map.put("price", item.getProduct().getPrice());
            map.put("quantity", item.getQuantity());
            return map;
        }).toList();

        return new ResponseEntity<>(cartItems, HttpStatus.OK);
    }
    @PutMapping("/update/{productId}")
    public ResponseEntity<?> updateCartQuantity(
            @PathVariable int productId,
            @RequestParam int quantity) {

        String userEmail = (String) httpSession.getAttribute("userloggedinsuccess");
        if (userEmail == null) {
            return new ResponseEntity<>("Please login first", HttpStatus.UNAUTHORIZED);
        }

        User user = userDao.getUserByEmailDao(userEmail);

        boolean updated = addToCartDao.updateProductQuantity(user, productId, quantity);

        if (updated) {
            if (quantity <= 0) {
                return new ResponseEntity<>("Product removed from cart", HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Cart updated successfully", HttpStatus.OK);
            }
        } else {
            return new ResponseEntity<>("Product not found in cart", HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/remove/{productId}")
    public ResponseEntity<?> removeFromCart(@PathVariable int productId) {
        String userEmail = (String) httpSession.getAttribute("userloggedinsuccess");
        if (userEmail == null) {
            return new ResponseEntity<>("Please login first", HttpStatus.UNAUTHORIZED);
        }

        User user = userDao.getUserByEmailDao(userEmail);

        boolean removed = addToCartDao.removeProductFromCart(user, productId);
        if (removed) {
            return new ResponseEntity<>("Product removed from cart", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Product not found in cart", HttpStatus.NOT_FOUND);
        }
    }


    }