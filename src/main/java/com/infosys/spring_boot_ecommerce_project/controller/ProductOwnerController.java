package com.infosys.spring_boot_ecommerce_project.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.ProductOwnerDao;
import com.infosys.spring_boot_ecommerce_project.dto.ProductOwnerRequest;
import com.infosys.spring_boot_ecommerce_project.entity.ProductOwner;

import com.infosys.spring_boot_ecommerce_project.mapper.ProductOwnerMapper;
import com.infosys.spring_boot_ecommerce_project.password.PasswordUtil;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value="/owner")
@CrossOrigin(origins = "http://localhost:3000")
public class ProductOwnerController {
    @Autowired    
	private ProductOwnerDao productOwnerDao;
    @Autowired
    private ProductOwnerMapper productOwnerMapper;
    @Autowired
    private HttpSession httpSession;

      
@PostMapping(value="/saveProductOwner")
	public ResponseEntity<?> saveProductOwnerController( @Valid @RequestBody ProductOwnerRequest productOwnerRequest) {
	
		ProductOwner productOwnerEntity=productOwnerMapper.toEntity(productOwnerRequest);
		String password=PasswordUtil.encodePassword(productOwnerEntity.getPassword());
		productOwnerEntity.setPassword(password);
ProductOwner productOwner2	=	productOwnerDao.saveProductOwnerDao(productOwnerEntity);
           
	return ResponseEntity.ok(productOwner2);
		
	}

@GetMapping(value="/login/{productOwnerEmail}/{productOwnerPassword}")
	public ResponseEntity<?> getProductOwnerByEmailDao(@PathVariable String productOwnerEmail,@PathVariable String productOwnerPassword) {
	     ProductOwner productOwner=productOwnerDao.getProductOwnerByEmailDao(productOwnerEmail);
	     if(productOwner!=null) {
	    	 String productOwnerDecodedpss=PasswordUtil.decodePassword(productOwner.getPassword());
	    	 if(productOwnerDecodedpss.equals(productOwnerPassword)) {
	    		 httpSession.setAttribute("productOwnerLoginSuccess", productOwner.getEmail());
	    		 return ResponseEntity.ok("login success for product owner");
	    	 }else {
	    		 return new ResponseEntity<>("Invalid password", HttpStatus.UNAUTHORIZED);
	    	 }
	     }
	
	     return new ResponseEntity<>("product owner  not found", HttpStatus.NOT_FOUND);
		
		
	}
//
//	@Override
//	public ProductOwner getProductOwnerByIdDao(int productOwnerId) {
//		
//		return productOwnerRepository.findById(productOwnerId).orElseThrow(()->new RuntimeException("given id not found"+productOwnerId));
//	}
//
//	@Override
//	public List<ProductOwner> getAllProductOwnerDao() {
//		
//		return productOwnerRepository.findAll();
//	}
	
}
