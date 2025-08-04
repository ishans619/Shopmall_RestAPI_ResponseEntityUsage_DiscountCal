package com.shopmall.shopmall.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shopmall.shopmall.model.Product;
import com.shopmall.shopmall.repository.ProductRepository;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepository productRepository;
	
	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}
	
	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}
	
	public Optional<Product> getProductById(Long id){
		return productRepository.findById(id);
	}
	
	public List<Product> getAllProducts(){
		return productRepository.findAll();
	}
	
	public Product updateProduct(Long id, Product product) {
		Optional<Product> thisProduct = productRepository.findById(id);
		if(thisProduct != null) {
			Product pro = thisProduct.get();
			pro.setName(product.getName());
			pro.setCategory(product.getCategory());
			pro.setPrice(product.getPrice());
			
			return productRepository.save(pro);
		}
		
		return null;
	}
	
	public void deleteProduct(Long id) {
		productRepository.deleteById(id);
	}
	
	public double processPurchase(Long id) {
		Product product = productRepository.findById(id).orElse(null);
		if(product == null) return -1;
		
		java.time.LocalDate today = java.time.LocalDate.now();
		
		if(today.getDayOfMonth() > 22) {
			return product.getPrice() * 0.9;
		}
		else {
			return product.getPrice();
		}	
	}
}
