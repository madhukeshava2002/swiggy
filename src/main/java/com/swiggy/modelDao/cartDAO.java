package com.swiggy.modelDao;

import java.util.List;

import com.swiggy.model.cart;

public interface cartDAO {
	
	//inserting cart
	boolean addToCart(cart c);
	
	//showing cart item for user
	List<cart>getcartItemByUser(int userId);
	
	//for update quantity
	boolean updateQuantity(int cartId,int quantity);
	
	//for removing an item
	boolean deleteCartItem(int cartId);
	
	//for cleaning cart after placing order
	boolean clearCart(int userId);
	

	
	

}