package com.cts.ecommerce.controller;

import com.cts.ecommerce.model.Product;
import com.cts.ecommerce.repository.ProductRepository;
import com.cts.ecommerce.repository.UserRepository;
import com.cts.ecommerce.service.ImageProcessingService;
import com.cts.ecommerce.service.OrderService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdminControllerUnitTest {

	@Mock private UserRepository userRepository;
	@Mock private ProductRepository productRepository;
	@Mock private OrderService orderService;
	@Mock private ImageProcessingService imageProcessingService;

	@InjectMocks private AdminController controller;

	@Test
	void dashboard_addsAttributesAndReturnsView() {
		Model model = new ConcurrentModel();
		String view = controller.dashboard(model);
		assertThat(view).isEqualTo("admin/dashboard");
	}

	@Test
	void products_returnsView() {
		Model model = new ConcurrentModel();
		String view = controller.products(model);
		assertThat(view).isEqualTo("admin/products");
	}

	@Test
	void createProduct_savesAndRedirects() throws Exception {
		MultipartFile file = mock(MultipartFile.class);
		when(file.isEmpty()).thenReturn(true);
		Product product = new Product();
		String result = controller.createProduct(product, file);
		verify(productRepository).save(any(Product.class));
		assertThat(result).isEqualTo("redirect:/admin/products");
	}

	@Test
	void deleteProduct_deletesAndRedirects() {
		String result = controller.deleteProduct(1L);
		verify(productRepository).deleteById(1L);
		assertThat(result).isEqualTo("redirect:/admin/products");
	}
}
