package com.example.productInventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productInventory.model.Product;
import com.example.productInventory.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository repo;
	
	public List<Product> getAllProducts(){
		return repo.findAll();
	}
	
	public Product addProduct(Product product) {
		return repo.save(product);
	}
	
	public Product updateProduct(Long id, Product p) {
		
		Product existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
		existing.setName(p.getName());
		existing.setCategory(p.getCategory());
		existing.setTotalStock(p.getTotalStock());
		existing.setAvailableStock(p.getAvailableStock());
		
		return repo.save(existing);
		
	}
	
	public Product reduceStock(Long id, int qty) {
		Product p = repo.findById(id).orElseThrow(()-> new RuntimeException("Product not found"));
		
		if(p.getAvailableStock()< qty) {
			throw new RuntimeException("insufficient stock");
		}
		p.setAvailableStock(p.getAvailableStock() - qty);
		return repo.save(p);
		
	}
	public Product maxAvailableStock() {
		return repo.findTopByOrderByAvailableStockDesc();
	}

}

