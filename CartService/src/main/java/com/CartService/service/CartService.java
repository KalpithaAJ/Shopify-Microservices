package com.CartService.service;

import com.CartService.dto.CartDTO;
import com.CartService.entity.CartItem;

public interface CartService {
    CartDTO getOrCreateGuestCart(String uuid);
    CartDTO addItemToCart(String uuid, Long userId, CartItem item);
    CartDTO linkCartToUser(String uuid, Long userId);
}