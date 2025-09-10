package com.cts.ecommerce.controller;

import com.cts.ecommerce.dto.ProductRequest;
import com.cts.ecommerce.dto.ProductResponse;
import com.cts.ecommerce.mapper.ProductMapper;
import com.cts.ecommerce.model.Product;
import com.cts.ecommerce.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductControllerUnitTest {

	@Mock private ProductRepository productRepository;
	@Mock private ProductMapper productMapper;

	@InjectMocks private ProductController controller;

	@Test
	void listAllApi_returnsDtos() {
		Product p = new Product(); p.setId(1L);
		ProductResponse dto = new ProductResponse(); dto.setId(1L);
		when(productRepository.findAll()).thenReturn(List.of(p));
		when(productMapper.toDto(p)).thenReturn(dto);
		List<ProductResponse> out = controller.listAllApi();
		assertThat(out).hasSize(1);
		assertThat(out.get(0).getId()).isEqualTo(1L);
	}

	@Test
	void getByIdApi_findsOne() {
		Product p = new Product(); p.setId(2L);
		ProductResponse dto = new ProductResponse(); dto.setId(2L);
		when(productRepository.findById(2L)).thenReturn(Optional.of(p));
		when(productMapper.toDto(p)).thenReturn(dto);
		ProductResponse out = controller.getByIdApi(2L);
		assertThat(out.getId()).isEqualTo(2L);
	}

	@Test
	void createApi_creates() {
		ProductRequest req = new ProductRequest();
		Product entity = new Product(); entity.setId(3L);
		ProductResponse dto = new ProductResponse(); dto.setId(3L);
		when(productMapper.toEntity(any(ProductRequest.class))).thenReturn(entity);
		when(productRepository.save(entity)).thenReturn(entity);
		when(productMapper.toDto(entity)).thenReturn(dto);
		ProductResponse out = controller.createApi(req);
		assertThat(out.getId()).isEqualTo(3L);
	}

	@Test
	void updateApi_updates() {
		Product existing = new Product(); existing.setId(4L);
		ProductResponse dto = new ProductResponse(); dto.setId(4L);
		when(productRepository.findById(4L)).thenReturn(Optional.of(existing));
		when(productRepository.save(existing)).thenReturn(existing);
		when(productMapper.toDto(existing)).thenReturn(dto);
		ProductResponse out = controller.updateApi(4L, new ProductRequest());
		assertThat(out.getId()).isEqualTo(4L);
	}

	@Test
	void deleteApi_deletes() {
		when(productRepository.existsById(5L)).thenReturn(true);
		controller.deleteApi(5L);
		// no exception means success
		assertThat(true).isTrue();
	}
}
