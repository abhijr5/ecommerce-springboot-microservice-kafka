package com.javahub.validation;

import java.util.Set;

import com.javahub.dto.UserRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserRequestValidator implements ConstraintValidator<ValidationUser, UserRequest>{
	
	private static final Set<String> ROLES = Set.of("CUSTOMER", "ADMIN", "SELLER");
	
	@Override
	public boolean isValid(UserRequest request,ConstraintValidatorContext context) {
		if(request == null)
			return true;
		
		boolean valid = true;
		
		String phone = request.getPhone();
		if(phone != null && !phone.isBlank() && !phone.matches("[6-9]\\d{9}")) {
			error(context, "phone", "Enter a valid 10 digit monile number");
			valid = false;
		}
		
		String role = request.getRole();
        if (role != null && !role.isBlank() && !ROLES.contains(role.trim().toUpperCase())) {
            error(context, "role", "Invalid role");
            valid = false;
        }
        
        String password = request.getPassword();
        if(password != null && !password.isBlank() && (password.length() < 8 || !password.matches(".*[A-Z].*") || !password.matches(".*[a-z].*")  || !password.matches(".*[0-9].*"))) {
        	error(context, "password", "Password must be at least 8 characters, uppercase, lowercase and a number");
			valid = false;
        }
        
        String email = request.getEmail();
        if(email != null && !email.isBlank() && !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
        	error(context, "email", "Enter a valid email address");
        valid = false;
    }
        
        
        return valid;
	}
	 private void error(ConstraintValidatorContext context, String field, String message) {
	        context.buildConstraintViolationWithTemplate(message)
	               .addPropertyNode(field)
	               .addConstraintViolation();
	    }

}
