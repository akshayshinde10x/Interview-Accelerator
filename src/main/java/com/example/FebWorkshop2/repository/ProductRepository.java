package com.example.FebWorkshop2.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.FebWorkshop2.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	List<Product> findByName(String name);
	
	List<Product> findByPriceGreaterThan(float price);
	
	List<Product> findByNameAndPriceGreaterThan(String name, float price);
	
	
	//JPQL
	@Query("SELECT p FROM Product p WHERE p.name = :name")  // select * from ecom_products where product_name = ?
	List<Product> findByNameJPQL(@Param("name") String name);
	
	//Native Query
	//@Query(value = "SELECT * FROM ecom_products WHERE name = :name", nativeQuery = true)
	@NativeQuery(value = "SELECT * FROM ecom_products WHERE name = :name")
	List<Product> findByNameNative(@Param("name") String name);
}
