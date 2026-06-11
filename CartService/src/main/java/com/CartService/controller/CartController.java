package com.CartService.controller;

import com.CartService.dto.CartDTO;
import com.CartService.entity.CartItem;
import com.CartService.service.CartService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/item")
    public ResponseEntity<CartDTO> addItem(
            @RequestHeader(value = "X-Cart-UUID", required = false) String uuid,
            @RequestParam(required = false) Long userId,
            @RequestBody CartItem item) {

        CartDTO updatedCart = cartService.addItemToCart(uuid, userId, item);

        HttpHeaders headers = new HttpHeaders();
        // Send down the UUID inside the custom tracking response header
        if (updatedCart.getUuid() != null) {
            headers.add("X-Cart-UUID", updatedCart.getUuid());
        }

        return ResponseEntity.ok().headers(headers).body(updatedCart);
    }

    @PostMapping("/login-bind")
    public ResponseEntity<CartDTO> bindCartOnLogin(
            @RequestHeader("X-Cart-UUID") String uuid,
            @RequestParam Long userId) {

        CartDTO userCart = cartService.linkCartToUser(uuid, userId);
        return ResponseEntity.ok(userCart);
    }
}