package com.cts.ecommerce.controller;

import com.cts.ecommerce.dto.CartResponse;
import com.cts.ecommerce.service.CartService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CartControllerUnitTest {

	@Mock private CartService cartService;
	@InjectMocks private CartController controller;

	private org.springframework.security.core.userdetails.UserDetails ud;

	@BeforeEach
	void setup() {
		ud = User.withUsername("john@example.com").password("x").roles("USER").build();
	}

	@Test
	void getCart_returnsDto() {
		when(cartService.getCart("john@example.com")).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		CartResponse out = controller.getCart(ud);
		assertThat(out.getCartId()).isEqualTo(1L);
	}

	@Test
	void add_remove_clear_and_quantities_work() {
		when(cartService.addToCart("john@example.com", 5L, 2)).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		when(cartService.removeFromCart("john@example.com", 5L)).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		when(cartService.clearCart("john@example.com")).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		when(cartService.increaseQuantity(anyLong())).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		when(cartService.decreaseQuantity(anyLong())).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));

		assertThat(controller.addToCart(ud, 5L, 2).getCartId()).isEqualTo(1L);
		assertThat(controller.removeFromCart(ud, 5L).getCartId()).isEqualTo(1L);
		assertThat(controller.clearCart(ud).getCartId()).isEqualTo(1L);
		assertThat(controller.increaseQuantity(9L).getCartId()).isEqualTo(1L);
		assertThat(controller.decreaseQuantity(9L).getCartId()).isEqualTo(1L);
	}
}
