package com.cts.ecommerce.controller;

import com.cts.ecommerce.dto.CartResponse;
import com.cts.ecommerce.service.CartService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import java.security.Principal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CartPageControllerUnitTest {

	@Mock private CartService cartService;
	@InjectMocks private CartPageController controller;

	@Test
	void viewCart_redirectsWhenNoPrincipal() {
		Model model = new ConcurrentModel();
		String view = controller.viewCart(null, model);
		assertThat(view).isEqualTo("redirect:/login");
	}

	@Test
	void viewCart_returnsCartViewWhenLoggedIn() {
		Model model = new ConcurrentModel();
		Principal principal = () -> "john@example.com";
		when(cartService.getCart("john@example.com")).thenReturn(new CartResponse(1L, java.util.List.of(), 0.0));
		String view = controller.viewCart(principal, model);
		assertThat(view).isEqualTo("cart");
	}
}
