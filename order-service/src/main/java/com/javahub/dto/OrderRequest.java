package com.javahub.dto;

import java.math.BigDecimal;
import java.util.List;

import com.javahub.validation.ValidationOrderItems;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
@ValidationOrderItems
public class OrderRequest {
	
	@NotNull(message = "User Id is required")
	private Long userId;
	
	@NotEmpty(message = "Order items cannot be empty")
	private List<OrderItemRequest> items;
	
	@Data
	public static class OrderItemRequest{
		
		
		private Long productId;
		
		
		private String productName;
		
		private Integer quantity;
		
		private BigDecimal price;
		
		
	}
}
