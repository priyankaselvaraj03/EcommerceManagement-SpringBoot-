package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.ProductEntity;
import com.example.demo.repository.ProductRepo;

@RestController
public class ProductController {

	@Autowired
	public ProductRepo repo;
	
	@PostMapping("/add")
	public String addProduct(@RequestBody ProductEntity  prod) {
		try {
		 repo.save(prod);
			return "Product added";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@PutMapping("/update")
	public String updateProduct(@RequestBody ProductEntity  prod) {
		try {
		 repo.save(prod);
			return "product updated";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@GetMapping("/get")
	public List<ProductEntity> getProduct() {
		try {
	      return repo.findAll();
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@DeleteMapping("/delete/{product_id}")
	public String deleteProduct(@PathVariable int product_id) {
		try {
	    ProductEntity prod = repo.getOne(product_id);
	    repo.delete(prod);
	    return "Product deleted";
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	@GetMapping("/get/{Id}")
	public ProductEntity getbyid(@PathVariable int Id) {
		try {
	    return repo.findById(Id).orElse(null);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
}
