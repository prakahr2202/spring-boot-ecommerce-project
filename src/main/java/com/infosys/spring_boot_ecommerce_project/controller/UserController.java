package com.infosys.spring_boot_ecommerce_project.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.infosys.spring_boot_ecommerce_project.dao.UserDao;

import com.infosys.spring_boot_ecommerce_project.dto.UserRequest;
import com.infosys.spring_boot_ecommerce_project.entity.User;

import com.infosys.spring_boot_ecommerce_project.mapper.UserMapper;
import com.infosys.spring_boot_ecommerce_project.password.PasswordUtil;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@RestController
@RequestMapping(value="/user")
@CrossOrigin(origins = "http://localhost:3000") 
public class UserController {
	@Autowired
  private UserDao userDao;
	@Autowired
	private UserMapper userMapper;
	@Autowired
	private HttpSession httpSession;
	

	@PostMapping(value="/saveUser")
	public ResponseEntity<?> saveUserDao(@Valid @org.springframework.web.bind.annotation.RequestBody UserRequest userRequest) {
		User user=userMapper.toEntity(userRequest);
		    String pass = PasswordUtil.encodePassword(user.getPassword());
		    user.setPassword(pass);
		    User user2 = userDao.saveUserDao(user);
		    return ResponseEntity.ok(user2);
	}


//	public User getUserByIdDao(int userId) {
//		
//		return userRepository.findById(userId).orElseThrow(()-> new RuntimeException("given id not found"+userId));
//	}
//
//
	@GetMapping(value="/login/{userEmail}/{userPassword}")
	public ResponseEntity<?> getUserByEmailDao(@PathVariable String userEmail,@PathVariable String userPassword) {
		System.out.println(userEmail+" this is you correct  "+userPassword);
		
	User user= userDao.getUserByEmailDao(userEmail);
		if(user!=null) {
		String userDbPassword	=PasswordUtil.decodePassword(user.getPassword());
		if(userDbPassword.equals(userPassword)) {
			httpSession.setAttribute("userloggedinsuccess", user.getEmail());
			return new ResponseEntity<>("User logged in successfully", HttpStatus.OK);
		} else {
            return new ResponseEntity<>("Invalid password", HttpStatus.UNAUTHORIZED);
        }
		}

  return new ResponseEntity<>("User not found", HttpStatus.NOT_FOUND);
  }
	
	
//
//
//	public List<User> getAllUserDao() {
//		
//		return userRepository.findAll();
//	}
    
}
