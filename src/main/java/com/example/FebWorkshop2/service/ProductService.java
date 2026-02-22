package com.example.FebWorkshop2.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.FebWorkshop2.entity.Product;
import com.example.FebWorkshop2.repository.ProductRepository;

@Service   // vs Component
public class ProductService {

	// Dependency Injection -> Inversion of Control (IoC)
	
	// 1. Field Injection
	@Autowired
	private ProductRepository repo;
	
	// 2. Constructor Injection
	private ProductRepository repo2;
	public ProductService(ProductRepository repo2) {
		this.repo2 = repo2;
	}
	
	public List<Product> getAllProducts() {
		return repo.findAll();
	}
	
	public String createProduct(Product product) {
		repo.save(product);
		return "Product created!";
	}
	
	
	public List<Product> getProductsByName(String name, float price) {
		return repo.findByNameAndPriceGreaterThan(name, price);
	}
	
	public List<Product> getProductsByNameJPQL(String name) {
		return repo.findByNameJPQL(name);
	}
}
