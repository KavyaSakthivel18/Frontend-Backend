package com.amazonlike.service;

import com.amazonlike.dto.CartDTO;
import com.amazonlike.dto.CartItemDTO;

public interface CartService {
    CartDTO getCartByUserId(Long userId);
    CartDTO addItemToCart(Long userId, CartItemDTO cartItemDTO);
    CartDTO updateCartItem(Long userId, Long itemId, Integer quantity);
    void removeItemFromCart(Long userId, Long itemId);
    void clearCart(Long userId);
}
