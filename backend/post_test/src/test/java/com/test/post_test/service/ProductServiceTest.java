package com.test.post_test.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.test.post_test.entity.Product;
import com.test.post_test.repository.ProductRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

	@Mock
	private ProductRepository repo;

	@InjectMocks
	private ProductService service;

	@Test
	void getByIdReturnsProductWithNameLaptop() {
		Product product = new Product();
		product.setId(1L);
		product.setName("Laptop");

		when(repo.findById(1L)).thenReturn(Optional.of(product));

		Product result = service.getById(1L);

		assertEquals("Laptop", result.getName());
	}
}
