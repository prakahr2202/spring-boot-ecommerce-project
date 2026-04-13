package com.infosys.spring_boot_ecommerce_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.ProductDao;
import com.infosys.spring_boot_ecommerce_project.entity.Admin;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.repository.AdminRepository;

@RestController
@RequestMapping(value="/admin")
public class AdminController {
	
	@Autowired
	private ProductDao productDao;
	@Autowired
	private AdminRepository adminRepository;

	@PutMapping(value="/update/{productId}")
	public ResponseEntity<?> updateProductController(@PathVariable int productId , @RequestBody Product updatedProduct){
		Product product=productDao.getProductByIdDao(productId);
		
		if(product==null) {
			return new ResponseEntity<>("Product not found ",HttpStatus.NOT_FOUND);
		}
		product.setName(updatedProduct.getName());
		product.setDescription(updatedProduct.getDescription());
		product.setStock(updatedProduct.getStock());
		product.setPrice(updatedProduct.getPrice());
		
		Product saveProduct=productDao.saveProductDao(product);
		return new ResponseEntity<>(saveProduct,HttpStatus.OK);
	}
	  @DeleteMapping("/deleteProduct/{productId}")
	    public ResponseEntity<?> deleteProduct(@PathVariable int productId) {
	        Product existingProduct = productDao.getProductByIdDao(productId);

	        if (existingProduct == null) {
	            return new ResponseEntity<>("❌ Product not found", HttpStatus.NOT_FOUND);
	        }

	        productDao.deleteProductById(productId);
	        return new ResponseEntity<>("✅ Product deleted successfully", HttpStatus.OK);
	    }
	  @PostMapping(value="/login/{adminEmail}/{adminPassword}")
	  public ResponseEntity<?> adminLogin(@PathVariable String adminEmail,@PathVariable String adminPassword){
		  Admin admin = adminRepository.findByEmail(adminEmail);

		    if (admin == null) {
		        return new ResponseEntity<>("❌ Admin not found", HttpStatus.NOT_FOUND);
		    }

		    if (!admin.getPassword().equals(adminPassword)) {
		        return new ResponseEntity<>("❌ Wrong password", HttpStatus.UNAUTHORIZED);
		    }

		    return new ResponseEntity<>("✅ Admin login successful", HttpStatus.OK);
}
}