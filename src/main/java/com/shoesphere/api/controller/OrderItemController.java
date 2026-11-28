package com.shoesphere.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shoesphere.api.entity.OrderItem;
import com.shoesphere.api.service.OrderItemService;

@RestController
@RequestMapping("/api/orderItems")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderItemController {
	@Autowired
	OrderItemService oiservice;
	@PostMapping("/add")
	public OrderItem addOrderItem(@RequestBody OrderItem orderItem)
	{
		return oiservice.addOrderItem(orderItem);
	}
	@PostMapping("/order/{orderId}")
	public List<OrderItem> getOrderItem(@PathVariable Long orderId)
	{
		return oiservice.getOrderItemsByOrderId(orderId);
	}
	@DeleteMapping("/{orderId}")
	public String deleteOrderItem(@PathVariable Long orderItemId)
	{
		 oiservice.deleteOrderItem(orderItemId);
		return "Order Item deleted Successfully!";
	}
}
