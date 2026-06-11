package com.CartService.service;

import com.CartService.dto.CartDTO;
import com.CartService.entity.Cart;
import com.CartService.exception.ResourceNotFoundException;
import com.CartService.mapper.CartMapper;
import com.CartService.repository.CartRepository;
import com.CartService.service.impl.CartServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CartServiceTest {

    @Mock
    private CartRepository cartRepository;

    @Mock
    private CartMapper cartMapper; // Added this mock to fix the NullPointerException!

    @InjectMocks
    private CartServiceImpl cartService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldThrowResourceNotFoundExceptionWhenUserCartNotFoundOnBind() {
        // Given
        String inputUuid = "guest-uuid-999";
        Long missingUserId = 404L;

        // Simulate that neither the guest cart nor the user cart exists in DB
        when(cartRepository.findByUuid(inputUuid)).thenReturn(Optional.empty());
        when(cartRepository.findByUserId(missingUserId)).thenReturn(Optional.empty());

        // When & Then
        ResourceNotFoundException exception = assertThrows(
                ResourceNotFoundException.class,
                () -> cartService.linkCartToUser(inputUuid, missingUserId)
        );

        // Verify the message inside the exception matches your implementation
        assertTrue(exception.getMessage().contains("No active cart found to bind for User ID: " + missingUserId));
    }
    @Test
    void shouldCreateNewCartWhenUuidIsMissing() {
        // Given
        Cart mockSavedCart = new Cart();
        mockSavedCart.setId(1L);
        mockSavedCart.setUuid("generated-test-uuid");

        CartDTO mockCartDTO = new CartDTO();
        mockCartDTO.setId(1L);
        mockCartDTO.setUuid("generated-test-uuid");

        when(cartRepository.save(any(Cart.class))).thenReturn(mockSavedCart);
        when(cartMapper.toCartDTO(mockSavedCart)).thenReturn(mockCartDTO); // Stubbing the mapper behavior

        // When
        CartDTO result = cartService.getOrCreateGuestCart(null);

        // Then
        assertNotNull(result);
        assertEquals("generated-test-uuid", result.getUuid());
        assertNull(result.getUserId());
        verify(cartRepository, times(1)).save(any(Cart.class));
    }

    @Test
    void shouldReturnExistingCartWhenUuidIsValid() {
        // Given
        String existingUuid = "test-uuid-12345";
        Cart existingCart = new Cart();
        existingCart.setId(1L);
        existingCart.setUuid(existingUuid);

        CartDTO mockCartDTO = new CartDTO();
        mockCartDTO.setId(1L);
        mockCartDTO.setUuid(existingUuid);

        when(cartRepository.findByUuid(existingUuid)).thenReturn(Optional.of(existingCart));
        when(cartMapper.toCartDTO(existingCart)).thenReturn(mockCartDTO); // Stubbing the mapper behavior

        // When
        CartDTO result = cartService.getOrCreateGuestCart(existingUuid);

        // Then
        assertNotNull(result);
        assertEquals(existingUuid, result.getUuid());
        verify(cartRepository, never()).save(any(Cart.class));
    }
}