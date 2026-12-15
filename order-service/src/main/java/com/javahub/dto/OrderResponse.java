package com.javahub.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.javahub.entity.OrderStatus;

import lombok.Data;

@Data
public class OrderResponse {
	

	private Long id;
	
	private String orderNumber;

	private Long userId;
	
	private BigDecimal totalAmount;
	
	private OrderStatus status;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	private List<OrderItemResponse> items;
	
	
	@Data
	public static class OrderItemResponse{
				
		private Long productId;
		
		private String productName;
		
		private Integer quantity;
		
		private BigDecimal price;
	}
	
}
