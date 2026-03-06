package com.example.productInventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.productInventory.model.Product;
import com.example.productInventory.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService service;
	
	@GetMapping
	public List<Product> getAll(){
		return service.getAllProducts();
	}
	
	@PostMapping
	public Product add(@RequestBody Product product) {
		return service.addProduct(product);
	}
	
	@PutMapping("/{id}")
	public Product update(@PathVariable Long id, @RequestBody Product product) {
		return service.updateProduct(id, product);
	}
	
	@PostMapping("/{id}/reduce")
    public Product reduceStock(@PathVariable Long id,
                               @RequestParam int qty) {
        return service.reduceStock(id, qty);
    }

    @GetMapping("/maxAvailableStock")
    public Product maxStock() {
        return service.maxAvailableStock();
    }

  

}
