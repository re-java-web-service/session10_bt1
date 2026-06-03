package com.bai1.service.impl;

import com.bai1.dto.CartRequest;
import com.bai1.entity.CartItem;
import com.bai1.repository.CartRepository;
import com.bai1.service.CartService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;

    @Override
    public CartItem addProduct(CartRequest request) {

        log.info(
                "Bắt đầu thêm sản phẩm. userId={}, productId={}, quantity={}",
                request.getUserId(),
                request.getProductId(),
                request.getQuantity()
        );

        Optional<CartItem> optional =
                cartRepository.findByUserIdAndProductId(
                        request.getUserId(),
                        request.getProductId()
                );

        CartItem item;

        if (optional.isPresent()) {

            item = optional.get();

            item.setQuantity(
                    item.getQuantity() + request.getQuantity()
            );

            log.info(
                    "Sản phẩm đã tồn tại. Cộng dồn số lượng mới={}",
                    item.getQuantity()
            );

        } else {

            item = CartItem.builder()
                    .userId(request.getUserId())
                    .productId(request.getProductId())
                    .quantity(request.getQuantity())
                    .build();

            log.info("Tạo mới sản phẩm trong giỏ hàng");
        }

        CartItem saved = cartRepository.save(item);

        log.info(
                "Thêm sản phẩm thành công. cartId={}",
                saved.getId()
        );

        return saved;
    }

    @Override
    public List<CartItem> getCartByUser(String userId) {

        log.info("Lấy giỏ hàng của user={}", userId);

        return cartRepository.findByUserId(userId);
    }

    @Override
    public CartItem findById(Long id) {

        return cartRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Không tìm thấy CartItem")
                );
    }

    @Override
    public CartItem update(Long id, CartRequest request) {

        CartItem item = findById(id);

        item.setUserId(request.getUserId());
        item.setProductId(request.getProductId());
        item.setQuantity(request.getQuantity());

        log.info("Cập nhật CartItem id={}", id);

        return cartRepository.save(item);
    }

    @Override
    public void delete(Long id) {

        cartRepository.deleteById(id);

        log.info("Xóa CartItem id={}", id);
    }
}
