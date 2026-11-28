package com.shoesphere.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shoesphere.api.entity.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
	List<CartItem> findByCart_CartId(Long cartId);
	Optional<CartItem> findByCart_CartIdAndShoe_Id(Long cartId, Long shoeId);
}
