package com.cts.ecommerce.controller;

import com.cts.ecommerce.service.OrderService;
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
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class OrdersPageControllerUnitTest {

	@Mock private OrderService orderService;
	@InjectMocks private OrdersPageController controller;

	@Test
	void orders_redirectsWhenNoPrincipal() {
		Model model = new ConcurrentModel();
		String view = controller.orders(model, null);
		assertThat(view).isEqualTo("redirect:/login");
	}

	@Test
	void orders_returnsOrdersViewWhenLoggedIn() {
		Model model = new ConcurrentModel();
		Principal principal = () -> "john@example.com";
		String view = controller.orders(model, principal);
		assertThat(view).isEqualTo("orders");
	}
}
