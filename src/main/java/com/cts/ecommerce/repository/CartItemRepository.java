package com.cts.ecommerce.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.cts.ecommerce.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {}
