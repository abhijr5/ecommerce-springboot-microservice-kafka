
package com.javahub.validation;

import java.math.BigDecimal;

import com.javahub.dto.OrderRequest;
import com.javahub.dto.OrderRequest.OrderItemRequest;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class OrderRequestValidator implements
        ConstraintValidator<ValidationOrderItems, OrderRequest> {

    @Override
    public boolean isValid(OrderRequest request,ConstraintValidatorContext context) {

        if (request == null) 
        	return true;

        
        boolean valid =true ;
		// User ID
        if (request.getUserId() == null || request.getUserId() <= 0 ) {
            error(context, "userId", "User ID must be greater than zero");
            valid = false;
        }

        // Order Items
        if (request.getItems() == null || request.getItems().isEmpty()) {
            error(context, "items", "Order items cannot be empty");
            valid = false;
        } else {
            for (int i = 0; i < request.getItems().size(); i++) {

                OrderItemRequest item = request.getItems().get(i);

                if (item == null) {
                    error(context, "items", i, null,
                            "Order item cannot be null");
                    valid = false;
                    continue;
                }

                if (item.getProductId() == null || item.getProductId() <= 0) {
                    error(context, "items", i, "productId",
                            "Product ID must be greater than zero");
                    valid = false;
                }

                if (item.getProductName() == null ||
                        item.getProductName().trim().isEmpty()) {
                    error(context, "items", i, "productName",
                            "Product name is required");
                    valid = false;
                }

                if (item.getQuantity() == null || item.getQuantity() <= 0 || item.getQuantity() >= 10) {
                    error(context, "items", i, "quantity",
                            "Quantity must be greater than zero and less than 10");
                    valid = false;
                }

                if (item.getPrice() == null ||
                        item.getPrice().compareTo(BigDecimal.ZERO) <= 0) {
                    error(context, "items", i, "price",
                            "Price must be greater than zero");
                    valid = false;
                }
            }
        }

        return valid;
    }

	private void error(ConstraintValidatorContext context, String field, String message) {
	
		context.buildConstraintViolationWithTemplate(message)
			   .addPropertyNode(field)
			   .addConstraintViolation();
			}
	 private void error(ConstraintValidatorContext context,String listField, int index, String field, String message) {

	        var builder = context.buildConstraintViolationWithTemplate(message)
	                .addPropertyNode(listField)
	                .inIterable()
	                .atIndex(index);

	        if (field != null) {
	            builder.addPropertyNode(field).addConstraintViolation();
	        } else {
	            builder.addConstraintViolation();
	        }
}
}
