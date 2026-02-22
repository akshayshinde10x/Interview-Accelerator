package com.example.FebWorkshop2.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v2")
public class ProductController2 {

	
	@PostMapping("/products")
	public String createProduct(@RequestBody List<String> product) {
		return "Product created!";
	}
}
