package com.example.productInventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.productInventory.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long>{
	Product findTopByOrderByAvailableStockDesc();

}
