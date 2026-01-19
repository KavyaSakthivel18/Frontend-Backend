package com.amazonlike.service.impl;

import com.amazonlike.dto.CartDTO;
import com.amazonlike.dto.CartItemDTO;
import com.amazonlike.dto.ProductDTO;
import com.amazonlike.entity.Cart;
import com.amazonlike.entity.CartItem;
import com.amazonlike.entity.Product;
import com.amazonlike.entity.User;
import com.amazonlike.exception.ResourceNotFoundException;
import com.amazonlike.exception.BadRequestException;
import com.amazonlike.repository.CartRepository;
import com.amazonlike.repository.ProductRepository;
import com.amazonlike.repository.UserRepository;
import com.amazonlike.service.CartService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {
    
    private static final Logger logger = LogManager.getLogger(CartServiceImpl.class);
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private ProductRepository productRepository;

    @Override
    public CartDTO getCartByUserId(Long userId) {
        logger.debug("Fetching cart for user ID: {}", userId);
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });
        return convertToDTO(cart);
    }

    @Override
    @Transactional
    public CartDTO addItemToCart(Long userId, CartItemDTO cartItemDTO) {
        logger.info("Adding item to cart for user ID: {}", userId);
        
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> {
                    User user = userRepository.findById(userId)
                            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
                    Cart newCart = new Cart();
                    newCart.setUser(user);
                    return cartRepository.save(newCart);
                });

        Product product = productRepository.findById(cartItemDTO.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + cartItemDTO.getProductId()));

        if (product.getStockQuantity() < cartItemDTO.getQuantity()) {
            throw new BadRequestException("Insufficient stock available");
        }

        CartItem existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct().getId().equals(cartItemDTO.getProductId()))
                .findFirst()
                .orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + cartItemDTO.getQuantity());
        } else {
            CartItem cartItem = new CartItem();
            cartItem.setCart(cart);
            cartItem.setProduct(product);
            cartItem.setQuantity(cartItemDTO.getQuantity());
            cart.getItems().add(cartItem);
        }

        cart.calculateTotal();
        cart = cartRepository.save(cart);
        logger.info("Item added to cart successfully for user ID: {}", userId);
        return convertToDTO(cart);
    }

    @Override
    @Transactional
    public CartDTO updateCartItem(Long userId, Long itemId, Integer quantity) {
        logger.info("Updating cart item {} for user ID: {}", itemId, userId);
        
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));

        CartItem cartItem = cart.getItems().stream()
                .filter(item -> item.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id: " + itemId));

        if (cartItem.getProduct().getStockQuantity() < quantity) {
            throw new BadRequestException("Insufficient stock available");
        }

        cartItem.setQuantity(quantity);
        cart.calculateTotal();
        cart = cartRepository.save(cart);
        logger.info("Cart item updated successfully for user ID: {}", userId);
        return convertToDTO(cart);
    }

    @Override
    @Transactional
    public void removeItemFromCart(Long userId, Long itemId) {
        logger.info("Removing cart item {} for user ID: {}", itemId, userId);
        
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));

        boolean removed = cart.getItems().removeIf(item -> item.getId().equals(itemId));
        if (!removed) {
            throw new ResourceNotFoundException("Cart item not found with id: " + itemId);
        }

        cart.calculateTotal();
        cartRepository.save(cart);
        logger.info("Cart item removed successfully for user ID: {}", userId);
    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        logger.info("Clearing cart for user ID: {}", userId);
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart not found for user id: " + userId));
        cart.getItems().clear();
        cart.calculateTotal();
        cartRepository.save(cart);
        logger.info("Cart cleared successfully for user ID: {}", userId);
    }

    private CartDTO convertToDTO(Cart cart) {
        CartDTO dto = new CartDTO();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUser().getId());
        dto.setItems(cart.getItems().stream()
                .map(this::convertCartItemToDTO)
                .collect(Collectors.toList()));
        dto.setTotalAmount(cart.getTotalAmount());
        return dto;
    }

    private CartItemDTO convertCartItemToDTO(CartItem cartItem) {
        CartItemDTO dto = new CartItemDTO();
        dto.setId(cartItem.getId());
        dto.setProductId(cartItem.getProduct().getId());
        dto.setQuantity(cartItem.getQuantity());
        
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(cartItem.getProduct().getId());
        productDTO.setName(cartItem.getProduct().getName());
        productDTO.setPrice(cartItem.getProduct().getPrice());
        productDTO.setImageUrl(cartItem.getProduct().getImageUrl());
        dto.setProduct(productDTO);
        
        return dto;
    }
}
