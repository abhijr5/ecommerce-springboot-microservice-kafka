
package com.javahub.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.javahub.dto.OrderRequest;
import com.javahub.entity.Order;
import com.javahub.entity.OrderItem;
import com.javahub.entity.OrderStatus;
import com.javahub.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    // Create Order
    public Order createOrder(OrderRequest request) {

        Order order = new Order();

        order.setOrderNumber("ORD-" + UUID.randomUUID());
        order.setUserId(request.getUserId());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal total = BigDecimal.ZERO;

        for (OrderRequest.OrderItemRequest itemRequest : request.getItems()) {

            OrderItem item = new OrderItem();

            item.setProductId(itemRequest.getProductId());
            item.setProductName(itemRequest.getProductName());
            item.setQuantity(itemRequest.getQuantity());
            item.setPrice(itemRequest.getPrice());

            item.setOrder(order);

            order.getItems().add(item);

        BigDecimal itemTotal = itemRequest.getPrice()
                    .multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            total = total.add(itemTotal);
        }

        order.setTotalAmount(total);

        return orderRepository.save(order);
    }
    
    
    //Get All Order
    
    	public List<Order> getAllOrders(){
    		return orderRepository.findAll();
    	}
    	
    
    //Get order By Id
    	
    	public Order getOrderById(Long id) {
    		return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order Not Found" + id));
    	}
    	
    	
    //Delete Order
    	public void deleteOrder(Long id) {
    		Order order = getOrderById(id);
    		orderRepository.delete(order);
    	}
    
    	
    //Update order
    	
    	public Order updateStatus(Long id, OrderStatus status) {
    		Order order = getOrderById(id);
    		
    		if(status == OrderStatus.CANCELLED) {
    			if(order.getStatus()==OrderStatus.SHIPPED ||
    			  order.getStatus()==OrderStatus.DELIVERED) {
    				throw new RuntimeException("Shipped Or Delivered Order Cannot be Cancelled");
    			}
    		}
    		order.setStatus(status);
    		return orderRepository.save(order);
    	}
}
