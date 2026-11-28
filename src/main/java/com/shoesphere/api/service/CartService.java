package com.shoesphere.api.service;

import java.util.List;

import com.shoesphere.api.entity.CartItem;


public interface CartService {
	CartItem addToCart(Long userId, Long shoeId, int quantity);
	List<CartItem> getCartItems(Long userId);
	void removeCart(Long userId);
}
