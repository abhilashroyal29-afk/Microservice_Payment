package com.microservice.order.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.order.dto.OrderResponse;
import com.microservice.order.dto.PaymentResponse;
import com.microservice.order.service.OrderService;
import com.microservice.order.service.PaymentClient;



import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderService orderService;
	@Autowired
	private PaymentClient paymentClient;
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getOrder(@PathVariable Long id) {
		
		OrderResponse response = orderService.getOrder(id);
		if(response == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(response);
	}
	@GetMapping("/{id}/payment")
	public PaymentResponse getPayment(@PathVariable Long id) {
		
		return paymentClient.makePayment(id);
		
	}

}
