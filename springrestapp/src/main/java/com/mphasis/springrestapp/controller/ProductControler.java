package com.mphasis.springrestapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import com.mphasis.springrestapp.model.Product;
import com.mphasis.springrestapp.service.ProductService;
@EnableWebMvc
@RestController
@RequestMapping("/api/v1/products")

public class ProductControler {
	@Autowired
private ProductService ps;
	
	@GetMapping
	public ResponseEntity<List<Product>> getProducts(){
		return ResponseEntity.ok(ps.getAllProducts());
	}
	
	@GetMapping("/{id}")

		public ResponseEntity<Product> getProducts(@PathVariable("id") String id){
		return new ResponseEntity<Product>(ps.getProduct(id),HttpStatus.OK);
			
		}
	@PostMapping
	 public ResponseEntity<List<Product>> addProduct(@RequestBody Product p){
		List<Product> saveProduct=ps.addProduct(p);
		return new ResponseEntity<> (saveProduct,HttpStatus.CREATED);
	}
    @DeleteMapping("/{id}")
    public ResponseEntity<Product> delProduct(@PathVariable("id") String id){
    	return new ResponseEntity<Product>(ps.delProduct(id),HttpStatus.OK);
    }
	}
	

