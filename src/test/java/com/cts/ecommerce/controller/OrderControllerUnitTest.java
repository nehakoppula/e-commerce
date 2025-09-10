package com.cts.ecommerce.controller;

import com.cts.ecommerce.model.Order;
import com.cts.ecommerce.service.OrderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderControllerUnitTest {

	@Mock private OrderService orderService;
	@InjectMocks private OrderController controller;

	private org.springframework.security.core.userdetails.UserDetails ud;

	@BeforeEach
	void setup() {
		ud = User.withUsername("john@example.com").password("x").roles("USER").build();
	}

	@Test
	void place_returnsOrder() {
		Order o = new Order(); o.setId(1L);
		when(orderService.placeOrder("john@example.com")).thenReturn(o);
		Order out = controller.place(ud);
		assertThat(out.getId()).isEqualTo(1L);
	}

	@Test
	void list_returnsOrders() {
		Order o = new Order(); o.setId(2L);
		when(orderService.getOrders("john@example.com")).thenReturn(List.of(o));
		List<Order> out = controller.list(ud);
		assertThat(out).hasSize(1);
	}
}
