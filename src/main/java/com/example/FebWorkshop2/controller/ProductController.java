package com.example.FebWorkshop2.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.FebWorkshop2.entity.Product;
import com.example.FebWorkshop2.service.ProductService;

@RestController    // vs Controller
@RequestMapping("/api/v1")
@RestControllerAdvice
public class ProductController {

	List<String> products = new ArrayList<>();
	
	@Autowired
	private ProductService service;
	
	@PostMapping("/products")
	public String createProduct(@RequestBody Product product) {
		return service.createProduct(product);
	}
	
	@GetMapping("/products")
	public List<Product> getProducts() {
		return service.getAllProducts();
	}

	@PutMapping("/products/{id}")
	public String updateProduct(@PathVariable int id, @RequestBody String product) {
		if (id >= 0 && id < products.size()) {
			products.set(id, product);
			return "Product updated!";
		} else {
			return "Product not found!";
		}
	}
	
	@DeleteMapping("/products")  // ?id=0
	public String deleteProduct(@RequestParam int id) {
		if (id >= 0 && id < products.size()) {
			products.remove(id);
			return "Product deleted!";
		} else {
			return "Product not found!";
		}
	}
	
	@GetMapping("/products/search")
	public List<Product> searchProducts(@RequestParam String name, @RequestParam float price) {
		return service.getProductsByName(name, price);
	}
	
	@GetMapping("/products/search/jpql")
	public List<Product> searchProductsJPQL(@RequestParam String name) {
		return service.getProductsByNameJPQL(name);
	}
	
	
	@ExceptionHandler(Exception.class)
	public String handleException(Exception e) {
		return "An error occurred: " + e.getMessage();
	}
}
