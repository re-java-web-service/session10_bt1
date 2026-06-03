package com.bai1.service;

import com.bai1.dto.CartRequest;
import com.bai1.entity.CartItem;

import java.util.List;

public interface CartService {

    CartItem addProduct(CartRequest request);

    List<CartItem> getCartByUser(String userId);

    CartItem findById(Long id);

    CartItem update(Long id, CartRequest request);

    void delete(Long id);
}
