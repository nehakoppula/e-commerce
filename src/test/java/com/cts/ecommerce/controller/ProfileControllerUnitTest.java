package com.cts.ecommerce.controller;

import com.cts.ecommerce.model.User;
import com.cts.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.ConcurrentModel;
import org.springframework.ui.Model;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfileControllerUnitTest {

	@Mock private UserRepository userRepository;
	@InjectMocks private ProfileController controller;

	@AfterEach
	void cleanup() {
		SecurityContextHolder.clearContext();
	}

	@Test
	void profilePage_returnsProfileView() {
		Authentication authentication = mock(Authentication.class);
		when(authentication.getName()).thenReturn("john@example.com");
		SecurityContext context = mock(SecurityContext.class);
		when(context.getAuthentication()).thenReturn(authentication);
		SecurityContextHolder.setContext(context);

		User u = new User(); u.setEmail("john@example.com");
		when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(u));

		Model model = new ConcurrentModel();
		String view = controller.profilePage(model);
		assertThat(view).isEqualTo("profile");
	}
}
