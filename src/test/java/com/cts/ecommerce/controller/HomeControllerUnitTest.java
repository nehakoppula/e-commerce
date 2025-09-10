package com.cts.ecommerce.controller;

import com.cts.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import java.security.Principal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class HomeControllerUnitTest {

	@Mock private ProductRepository productRepository;
	@InjectMocks private HomeController controller;

	@Test
	void landingPage_returnsLanding() {
		Model model = new ConcurrentModel();
		Principal principal = mock(Principal.class);
		String view = controller.landingPage(model, principal);
		assertThat(view).isEqualTo("landing");
	}
}
