package com.shoesphere.api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.*;
@Entity
@Table(
	name="cart_items",
	uniqueConstraints= {
			@UniqueConstraint(
			  columnNames = {"cart_id", "shoe_id"}
			)
	}
)
	
public class CartItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long cartItemId;
	@ManyToOne
	@JoinColumn(name="cart_id", nullable=false)
	private Cart cart;
	@ManyToOne
	@JoinColumn(name="shoe_id", nullable=false)
	private Shoe shoe;
	private int quantity;
	public Long getCartItemId() {
		return cartItemId;
	}
	public void setCartItemId(Long cartItemId) {
		this.cartItemId = cartItemId;
	}
	public Cart getCart() {
		return cart;
	}
	public void setCart(Cart cart) {
		this.cart = cart;
	}
	public Shoe getShoe() {
		return shoe;
	}
	public void setShoe(Shoe shoe) {
		this.shoe = shoe;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
}
