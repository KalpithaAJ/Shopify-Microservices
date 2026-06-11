package com.CartService.mapper;

import com.CartService.dto.CartDTO;
import com.CartService.dto.CartItemDTO;
import com.CartService.entity.Cart;
import com.CartService.entity.CartItem;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class CartMapper {

    private final ModelMapper modelMapper;

    public CartMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public CartDTO toCartDTO(Cart cart) {
        if (cart == null) return null;
        return modelMapper.map(cart, CartDTO.class);
    }

    public CartItemDTO toCartItemDTO(CartItem item) {
        if (item == null) return null;
        return modelMapper.map(item, CartItemDTO.class);
    }

    public CartItem toCartItemEntity(CartItemDTO dto) {
        if (dto == null) return null;
        return modelMapper.map(dto, CartItem.class);
    }
}