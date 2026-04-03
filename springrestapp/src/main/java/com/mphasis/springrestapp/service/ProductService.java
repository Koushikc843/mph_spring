package com.mphasis.springrestapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mphasis.springrestapp.model.Product;
@Service
public class ProductService {
	private List<Product> products=new ArrayList<>();
	
	public ProductService() {
		products.add(new Product("P1","Memory card",1400));
		products.add(new Product("P2","Mouse",800));
		
	}

	public List<Product> getAllProducts() {
		return products;
	}
	public Product getProduct(String id){
		return products.stream().filter(p->p.getId().equals(id)).findFirst().get();
		
	}
	public List<Product> addProduct(Product p) {
		products.add(p);
		return products;
	}
	public Product delProduct(String id) {
		Product p=getProduct(id);
		if(products.remove(p))
			return p;
		else
			return null;
	}


}

