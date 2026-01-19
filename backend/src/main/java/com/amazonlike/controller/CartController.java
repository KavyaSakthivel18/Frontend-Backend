package com.amazonlike.controller;

import com.amazonlike.dto.CartDTO;
import com.amazonlike.dto.CartItemDTO;
import com.amazonlike.service.CartService;
import com.amazonlike.util.SecurityUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@Tag(name = "Cart", description = "Shopping cart management APIs")
@SecurityRequirement(name = "bearerAuth")
public class CartController {
    
    @Autowired
    private CartService cartService;
    
    @Autowired
    private SecurityUtil securityUtil;

    @GetMapping
    @Operation(summary = "Get User Cart", description = "Retrieve the current user's shopping cart")
    public ResponseEntity<CartDTO> getCart(Authentication authentication) {
        Long userId = securityUtil.getUserIdFromAuthentication(authentication);
        CartDTO cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }

    @PostMapping("/items")
    @Operation(summary = "Add Item to Cart", description = "Add a product to the shopping cart")
    public ResponseEntity<CartDTO> addItemToCart(
            @Valid @RequestBody CartItemDTO cartItemDTO,
            Authentication authentication) {
        Long userId = securityUtil.getUserIdFromAuthentication(authentication);
        CartDTO cart = cartService.addItemToCart(userId, cartItemDTO);
        return ResponseEntity.ok(cart);
    }

    @PutMapping("/items/{itemId}")
    @Operation(summary = "Update Cart Item", description = "Update the quantity of an item in the cart")
    public ResponseEntity<CartDTO> updateCartItem(
            @PathVariable Long itemId,
            @RequestParam Integer quantity,
            Authentication authentication) {
        Long userId = securityUtil.getUserIdFromAuthentication(authentication);
        CartDTO cart = cartService.updateCartItem(userId, itemId, quantity);
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping("/items/{itemId}")
    @Operation(summary = "Remove Item from Cart", description = "Remove an item from the shopping cart")
    public ResponseEntity<Void> removeItemFromCart(
            @PathVariable Long itemId,
            Authentication authentication) {
        Long userId = securityUtil.getUserIdFromAuthentication(authentication);
        cartService.removeItemFromCart(userId, itemId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping
    @Operation(summary = "Clear Cart", description = "Remove all items from the shopping cart")
    public ResponseEntity<Void> clearCart(Authentication authentication) {
        Long userId = securityUtil.getUserIdFromAuthentication(authentication);
        cartService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
}
