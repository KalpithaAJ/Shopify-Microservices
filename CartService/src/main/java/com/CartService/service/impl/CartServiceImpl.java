package com.CartService.service.impl;

import com.CartService.dto.CartDTO;
import com.CartService.entity.Cart;
import com.CartService.entity.CartItem;
import com.CartService.exception.ResourceNotFoundException; // Added Import
import com.CartService.mapper.CartMapper;
import com.CartService.repository.CartRepository;
import com.CartService.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartMapper cartMapper;

    // Injected both Repository and Mapper via Constructor Injection
    public CartServiceImpl(CartRepository cartRepository, CartMapper cartMapper) {
        this.cartRepository = cartRepository;
        this.cartMapper = cartMapper;
    }

    @Override
    @Transactional
    public CartDTO getOrCreateGuestCart(String uuid) {
        if (uuid == null || uuid.isBlank()) {
            Cart newCart = new Cart();
            newCart.setUuid(UUID.randomUUID().toString());
            return cartMapper.toCartDTO(cartRepository.save(newCart));
        }

        Cart cart = cartRepository.findByUuid(uuid)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUuid(UUID.randomUUID().toString());
                    return cartRepository.save(newCart);
                });

        return cartMapper.toCartDTO(cart);
    }

    @Override
    @Transactional
    public CartDTO addItemToCart(String uuid, Long userId, CartItem item) {
        Cart cart;
        if (userId != null) {
            cart = cartRepository.findByUserId(userId)
                    .orElseGet(() -> {
                        Cart newCart = new Cart();
                        newCart.setUserId(userId);
                        return cartRepository.save(newCart);
                    });
        } else {
            // Find or build a guest cart context using the internal logic
            if (uuid == null || uuid.isBlank()) {
                cart = new Cart();
                cart.setUuid(UUID.randomUUID().toString());
                cart = cartRepository.save(cart);
            } else {
                cart = cartRepository.findByUuid(uuid).orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUuid(UUID.randomUUID().toString());
                    return cartRepository.save(newCart);
                });
            }
        }

        cart.addCartItem(item);
        return cartMapper.toCartDTO(cartRepository.save(cart));
    }

    @Override
    @Transactional
    public CartDTO linkCartToUser(String uuid, Long userId) {
        Cart finalCart = cartRepository.findByUuid(uuid).map(guestCart -> {
            return cartRepository.findByUserId(userId).map(userCart -> {
                // Transfer anonymous items over to the registered user cart profile
                guestCart.getItems().forEach(userCart::addCartItem);
                cartRepository.delete(guestCart);
                return cartRepository.save(userCart);
            }).orElseGet(() -> {
                // Promote guest cart structure straight into user cart profile
                guestCart.setUserId(userId);
                return cartRepository.save(guestCart);
            });
        }).orElseGet(() -> cartRepository.findByUserId(userId).orElseThrow(
                // Replaced generic RuntimeException with your clean custom exception
                () -> new ResourceNotFoundException("No active cart found to bind for User ID: " + userId)
        ));

        return cartMapper.toCartDTO(finalCart);
    }
}