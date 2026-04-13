package com.infosys.spring_boot_ecommerce_project.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.AddToCartDao;
import com.infosys.spring_boot_ecommerce_project.dao.EmailDao;
import com.infosys.spring_boot_ecommerce_project.dao.OrderDao;
import com.infosys.spring_boot_ecommerce_project.dao.ProductDao;
import com.infosys.spring_boot_ecommerce_project.dao.UserDao;
import com.infosys.spring_boot_ecommerce_project.entity.AddToCart;
import com.infosys.spring_boot_ecommerce_project.entity.Order;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.entity.User;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping(value="/order")
public class OrderContoller {
	@Autowired
	private EmailDao emailDao;
	@Autowired
	private AddToCartDao addToCartDao;
	@Autowired
	private HttpSession httpSession;
	@Autowired
	private UserDao userDao;
	@Autowired
	private ProductDao productDao;
	@Autowired
	private OrderDao orderDao;
   @PostMapping(value="/placeOrder/{productId}/{quantity}")
	public ResponseEntity<?> placeSingleOrderController(@PathVariable(name="productId") int productId,@PathVariable(name="quantity") int quantity){
	String userEmail=(String) httpSession.getAttribute("userloggedinsuccess");
	Map<String, Object> map=new HashMap<>();
	if(userEmail!=null) {
		User user=userDao.getUserByEmailDao(userEmail);
		Product product=productDao.getProductByIdDao(productId);
		if(product.getStock()>=quantity) {
		Order order=new Order();
		order.setUser(user);
		order.setPrice(quantity*product.getPrice());
		order.setQuantity(quantity);
		order.setProducts(new ArrayList<Product>(Arrays.asList(product)));
		Order order2=orderDao.saveSingleProduct(order);
		product.setStock(product.getStock()-quantity);
		// send email
		String subject = "Order Confirmation - Order ID " + order2.getOrderid();
		String body = "Hello " + user.getName() + ",\n\n" +
		              "Thank you for your order!\n" +
		              "Product: " + product.getName() + "\n" +
		              "Quantity: " + quantity + "\n" +
		              "Total Price: ₹" + order2.getPrice() + "\n\n" +
		              "We will notify you once your order is shipped.";

		emailDao.sendOrderConfirmation(user.getEmail(), subject, body);
		productDao.saveProductDao(product);
		 map.put("message", "Order placed successfully");
         map.put("order details", order2);
         map.put("remaining stock", product.getStock());

		return new ResponseEntity<>(map,HttpStatus.CREATED);
	}else {
		 map.put("message", "Not enough stock available. Only " + product.getStock() + " left.");
         return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
	}
		
	}
	 map.put("message", "Please login as user to place an order.");
	    map.put("order details", null);
    return new ResponseEntity<>(map, HttpStatus.UNAUTHORIZED);
	}
   @PostMapping("/placeCartOrder")
   public ResponseEntity<?> placeCartOrderController() {
       String userEmail = (String) httpSession.getAttribute("userloggedinsuccess");
       Map<String, Object> map = new HashMap<>();

       if (userEmail == null) {
           map.put("message", "Please login as user to place an order.");
           map.put("order details", null);
           return new ResponseEntity<>(map, HttpStatus.UNAUTHORIZED);
       }

       User user = userDao.getUserByEmailDao(userEmail);
       AddToCart cart = addToCartDao.getCartByUser(user);

       if (cart == null || cart.getItems().isEmpty()) {
           map.put("message", "Cart is empty. Cannot place an order.");
           return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
       }

       // Check stock availability
       for (var item : cart.getItems()) {
           if (item.getProduct().getStock() < item.getQuantity()) {
               map.put("message", "Not enough stock for product: " + item.getProduct().getName());
               return new ResponseEntity<>(map, HttpStatus.BAD_REQUEST);
           }
       }

       // Deduct stock & calculate total price
       double totalPrice = 0;
       for (var item : cart.getItems()) {
           Product product = item.getProduct();
           int qty = item.getQuantity();
           product.setStock(product.getStock() - qty);
           productDao.saveProductDao(product);
           totalPrice += product.getPrice() * qty;
       }

       // Create order
       Order order = new Order();
       order.setUser(user);
       order.setQuantity(cart.getItems().stream().mapToInt(i -> i.getQuantity()).sum());
       order.setPrice(totalPrice);
       order.setProducts(cart.getItems().stream().map(i -> i.getProduct()).toList());

       Order savedOrder = orderDao.saveSingleProduct(order);

       // Clear the cart after order
       addToCartDao.clearCart(user);
    // send email
       String subject = "Cart Order Confirmation - Order ID " + savedOrder.getOrderid();
       String body = "Hello " + user.getName() + ",\n\n" +
                     "Your cart order has been placed successfully!\n" +
                     "Total Items: " + order.getQuantity() + "\n" +
                     "Total Price: ₹" + savedOrder.getPrice() + "\n\n" +
                     "We will notify you once your order is shipped.";

       emailDao.sendOrderConfirmation(user.getEmail(), subject, body);

       map.put("message", "Cart order placed successfully");
       map.put("order details", savedOrder);

       return new ResponseEntity<>(map, HttpStatus.CREATED);
   }

}
