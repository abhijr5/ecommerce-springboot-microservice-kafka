package com.javahub.validation;

import java.util.Set;

import com.javahub.dto.PaymentRequest;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PaymentRequestValidator implements ConstraintValidator<ValidationPayment, PaymentRequest> {
	
	public static final Set<String> Methods = Set.of("CARD", "CREDIT_CARD", "DEBIT_CARD", "UPI", "NET_BANKING",
            "BANK_TRANSFER", "CASH", "CASH_ON_DELIVERY", "COD");
	
	 @Override
	 public boolean isValid(PaymentRequest request, ConstraintValidatorContext context) {
	        if (request == null) {
	            return true;
	        }

	        boolean valid = true;
	 
	        if (request.getOrderId() != null && request.getOrderId() <= 0) {
	            error(context, "orderId", "Order ID must be greater than zero");
	            valid = false;
	        }
	
	        if (request.getUserId() != null && request.getUserId() <= 0) {
	            error(context, "userId", "User ID must be greater than zero");
	            valid = false;
	        }
	 
	 String method = request.getPaymentMethod();
	 if(method != null && !method.isBlank() && !method.contains(method.trim().toUpperCase())) {
		 error(context, "paymentMethod", "Invalid payment method");
         valid = false;
	 }
		 return valid;

	}
		private void error(ConstraintValidatorContext context,String field , String message) {
			context.buildConstraintViolationWithTemplate(message)
					.addPropertyNode(field)
					.addConstraintViolation();
		}

}

