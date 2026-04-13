package com.infosys.spring_boot_ecommerce_project.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ProductOwnerRequest (
		@NotBlank(message="name should not be null")
		 @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
        String name,
        @NotBlank(message="email must be not blank")
	    @Email(message = "Invalid email format")
	 String email,
     @NotBlank(message = "Password must not be blank")
		@Pattern(
			    regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$",
			    message = "Password must be at least 8 characters long, contain upper & lowercase letters, a digit, and a special character"
			)
	 String password,
     @NotNull(message = "Phone number is required")
	 long phone
	 
		
){}				
