package com.test.post_test.service;

import com.test.post_test.entity.Product;
import com.test.post_test.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

	@Autowired
	private ProductRepository repo;

	public Product getById(Long id) {
		return repo.findById(id).orElseThrow();
	}
}
