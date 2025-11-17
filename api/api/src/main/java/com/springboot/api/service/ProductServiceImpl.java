package com.springboot.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.springboot.api.dao.ProductDao;
import com.springboot.api.entity.Product;
@Service
public class ProductServiceImpl implements ProductService {
	
	@Autowired
	private ProductDao productDao;

	@Override
	public Product addProduct(Product product) {
		// TODO Auto-generated method stub
		return productDao.save(product);
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productDao.findAll();
	}

	@Override
	public Optional<Product> getProductId(long id) {
		// TODO Auto-generated method stub
		return productDao.findById(id);
	}

	@Override
	public Product updateProduct(long id, Product product) {
		return productDao.save(product);
		//return null;
	}
	

}
