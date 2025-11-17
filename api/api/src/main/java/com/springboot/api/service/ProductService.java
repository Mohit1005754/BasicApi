package com.springboot.api.service;

import java.util.List;
import java.util.Optional;

//import org.springframework.http.ResponseEntity;

import com.springboot.api.entity.Product;

public interface ProductService {
	public Product addProduct(Product product);
	public List<Product> getAllProducts();
	public Optional<Product> getProductId(long id);
	public Product updateProduct(long id,Product product);
	

}
