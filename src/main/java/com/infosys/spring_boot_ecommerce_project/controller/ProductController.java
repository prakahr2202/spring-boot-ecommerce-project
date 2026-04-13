package com.infosys.spring_boot_ecommerce_project.controller;

import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.infosys.spring_boot_ecommerce_project.dao.ProductDao;
import com.infosys.spring_boot_ecommerce_project.dao.ProductOwnerDao;
import com.infosys.spring_boot_ecommerce_project.entity.Product;
import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping(value="/product")
public class ProductController {
	@Autowired
	private ProductOwnerDao productOwnerDao;
	@Autowired
	private ProductDao productDao;
	
	@Autowired
     private HttpSession httpSession;
	
	@PostMapping(value="/saveProduct")
	public ResponseEntity<?> saveProductController(@RequestPart Product product,@RequestPart MultipartFile imageFile ){
	       String prodcutOwneremail= (String) httpSession.getAttribute("productOwnerLoginSuccess");	
	       if(prodcutOwneremail!=null) {
	    	   ProductOwner productOwner=productOwnerDao.getProductOwnerByEmailDao(prodcutOwneremail);
	    	   product.setOwner(productOwner);
	    	   product.setVerification("no");
	    	   
	    		try {
	    			Product product1=productDao.saveProductImageDao(product,imageFile);	
	    			return new ResponseEntity<>(product1,HttpStatus.CREATED);
	    				}
	    				catch(Exception e) {
	    					return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
	    				}
	  		
	       }
	       else {
	           
	           return new ResponseEntity<>("Login first as product owner", HttpStatus.UNAUTHORIZED);
	       }
	}
	@GetMapping(value="/all")
public List<Product> getAllProduct() {
		
		return productDao.getAllProduct();
	}
	@GetMapping(value="/ownerProducts")
	public List<Product> getAllProductOfOwner(HttpSession httpSession) {
		String ownerEmail=(String) httpSession.getAttribute("productOwnerLoginSuccess");
		if(ownerEmail==null) {
			 throw new RuntimeException("Owner not logged in");
		}
		ProductOwner productOwner=productOwnerDao.getProductOwnerByEmailDao(ownerEmail);
		if(productOwner==null) {
			 throw new RuntimeException("Owner not found");
		}
		return productDao.getAllProductOfOwner(productOwner.getId());
	}
	@DeleteMapping(value="/removeProduct/{productId}")
	public ResponseEntity<?> deleteProductByIdContontroller(@PathVariable int productId){
	boolean deleted=	productDao.deleteProductById(productId);
	if(deleted) {
		return ResponseEntity.ok(Map.of("message", "Product removed succesfully"));
	}else {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message","Product not deleted"));
	}
	}
	@PostMapping(value="/addProduct")
	public ResponseEntity<?> addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
		try {
	Product product1=productDao.saveProductImageDao(product,imageFile);	
	return new ResponseEntity<>(product1,HttpStatus.CREATED);
		}
		catch(Exception e) {
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
		}
	@GetMapping(value="/getProductImage/{productId}/image")
	public ResponseEntity<byte[]> getImageProductById(@PathVariable int productId){
		Product product=productDao.getProductByIdDao(productId);
		byte[] imageFile=product.getImageData();
		return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).body(imageFile);
	}
	@GetMapping(value="/search")
	public ResponseEntity<List<Product>> searchProductsController(@RequestParam String keyword){
		System.out.println("keyword:"+keyword);
		List<Product> products=productDao.searchProducts(keyword);
		return new ResponseEntity<>(products,HttpStatus.OK);
	}
}
