package com.infosys.spring_boot_ecommerce_project.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthController {
	
    @GetMapping("/session/check")
    public ResponseEntity<?> checkSession(HttpSession session) {
    	 if (session.getAttribute("productOwnerLoginSuccess") != null) {
    	        return ResponseEntity.ok("OWNER");
    	    } else if (session.getAttribute("userLoginSuccess") != null) {
    	        return ResponseEntity.ok("USER");
    	    }
    	    return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("No active session");
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok("Logged out successfully");
    }
}