package com.bai1.controller;

import com.bai1.dto.CartRequest;
import com.bai1.entity.CartItem;
import com.bai1.service.CartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@Slf4j
@Validated
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addProduct(
            @Valid @RequestBody CartRequest request
    ) {

        log.info(
                "Nhận request thêm sản phẩm userId={}, productId={}",
                request.getUserId(),
                request.getProductId()
        );

        return ResponseEntity.ok(
                cartService.addProduct(request)
        );
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(
            @PathVariable String userId
    ) {

        log.info("Request lấy giỏ hàng user={}", userId);

        return ResponseEntity.ok(
                cartService.getCartByUser(userId)
        );
    }
}