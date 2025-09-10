package com.cts.ecommerce.controller;

import com.cts.ecommerce.model.User;
import com.cts.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class LoginControllerUnitTest {

	@Mock private UserRepository userRepository;
	@InjectMocks private LoginController controller;

	@Test
	void showRegisterForm_returnsRegisterView() {
		Model model = new ConcurrentModel();
		String view = controller.showRegisterForm(model);
		assertThat(view).isEqualTo("register");
	}

	@Test
	void registerUser_savesAndReturnsLogin() {
		Model model = new ConcurrentModel();
		String view = controller.registerUser(new User(), model);
		verify(userRepository).save(any(User.class));
		assertThat(view).isEqualTo("login");
	}

	@Test
	void showLoginForm_returnsLogin() {
		Model model = new ConcurrentModel();
		String view = controller.showLoginForm(model);
		assertThat(view).isEqualTo("login");
	}
}
