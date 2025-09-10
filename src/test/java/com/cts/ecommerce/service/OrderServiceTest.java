package com.cts.ecommerce.service;

import com.cts.ecommerce.model.*;
import com.cts.ecommerce.repository.CartRepository;
import com.cts.ecommerce.repository.OrderRepository;
import com.cts.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

	@Mock
	private OrderRepository orderRepository;
	@Mock
	private UserRepository userRepository;
	@Mock
	private CartRepository cartRepository;

	@InjectMocks
	private OrderService orderService;

	private User user;
	private Cart cart;

	@BeforeEach
	void setUp() {
		user = new User();
		user.setId(1L);
		user.setEmail("john@example.com");

		cart = new Cart();
		cart.setId(10L);
		cart.setUser(user);
		cart.setItems(new ArrayList<>());
	}

	@Test
	void placeOrder_transfersCartItemsAndClearsCart() {
		Product p1 = new Product(); p1.setId(1L); p1.setName("A"); p1.setPrice(100.0);
		Product p2 = new Product(); p2.setId(2L); p2.setName("B"); p2.setPrice(50.0);

		CartItem ci1 = new CartItem(); ci1.setCart(cart); ci1.setProduct(p1); ci1.setQuantity(2);
		CartItem ci2 = new CartItem(); ci2.setCart(cart); ci2.setProduct(p2); ci2.setQuantity(1);
		cart.getItems().add(ci1);
		cart.getItems().add(ci2);

		when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));
		when(cartRepository.findByUser(user)).thenReturn(Optional.of(cart));
		when(orderRepository.save(any(Order.class))).thenAnswer(inv -> inv.getArgument(0));

		Order saved = orderService.placeOrder(user.getEmail());

		assertThat(saved.getUser()).isEqualTo(user);
		assertThat(saved.getItems()).hasSize(2);
		assertThat(saved.getTotalPrice()).isEqualTo(250.0);
		assertThat(cart.getItems()).isEmpty();
		verify(cartRepository).save(cart);
	}

	@Test
	void getOrders_returnsOrdersForUser() {
		when(userRepository.findByEmail(user.getEmail())).thenReturn(Optional.of(user));

		List<Order> orders = List.of(new Order(), new Order());
		when(orderRepository.findByUserOrderByCreatedAtDesc(user)).thenReturn(orders);

		List<Order> result = orderService.getOrders(user.getEmail());
		assertThat(result).hasSize(2);
	}
}
