package com.cts.ecommerce.controller;

import com.cts.ecommerce.dto.AuthResponse;
import com.cts.ecommerce.dto.LoginRequest;
import com.cts.ecommerce.dto.RegisterRequest;
import com.cts.ecommerce.model.Role;
import com.cts.ecommerce.model.User;
import com.cts.ecommerce.repository.UserRepository;
import com.cts.ecommerce.service.JwtUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.servlet.http.HttpServletResponse;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthControllerUnitTest {

	@Mock private AuthenticationManager authenticationManager;
	@Mock private UserRepository userRepository;
	@Mock private PasswordEncoder passwordEncoder;
	@Mock private JwtUtil jwtUtil;

	@InjectMocks private AuthController controller;

	@Test
	void register_returnsAuthResponse() {
		RegisterRequest req = new RegisterRequest();
		req.setUsername("john");
		req.setPassword("secret");
		req.setConfirmPassword("secret");
		req.setEmail("john@example.com");
		req.setFirstName("John");
		req.setLastName("Doe");
		req.setPhoneNumber("+1234567890");

		when(userRepository.existsByUsername("john")).thenReturn(false);
		when(userRepository.existsByEmail("john@example.com")).thenReturn(false);
		when(passwordEncoder.encode("secret")).thenReturn("enc");
		when(jwtUtil.generateToken("john@example.com")).thenReturn("token");
		when(userRepository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));

		AuthResponse res = controller.register(req);
		assertThat(res.getToken()).isEqualTo("token");
	}

	@Test
	void login_returnsResponseEntity() {
		LoginRequest req = new LoginRequest();
		req.setEmail("john@example.com");
		req.setPassword("secret");
		Authentication auth = new UsernamePasswordAuthenticationToken("john@example.com", "secret");
		when(authenticationManager.authenticate(any())).thenReturn(auth);

		User user = new User(); user.setUsername("john"); user.setEmail("john@example.com");
		when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(user));
		when(jwtUtil.generateToken("john@example.com")).thenReturn("token");

		HttpServletResponse response = mock(HttpServletResponse.class);
		ResponseEntity<?> res = controller.login(req, response);
		assertThat(res.getStatusCode().is2xxSuccessful()).isTrue();
	}
}
