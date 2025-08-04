package com.shopmall.shopmall.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopmall.shopmall.model.Product;
import com.shopmall.shopmall.service.ProductService;

@RestController
@RequestMapping("/shopmall")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<Product> add(@RequestBody Product product){
		Product saved = productService.saveProduct(product);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getById(@PathVariable Long id){
		Product pro = productService.getProductById(id).orElse(null);
		if(pro == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(pro);
	}
	
	@GetMapping
	public ResponseEntity<List<Product>> getAll(){
		List<Product> products = productService.getAllProducts();
		return ResponseEntity.ok(products);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product){
		Product updatedProduct = productService.updateProduct(id, product);
		if(updatedProduct != null) {
			return ResponseEntity.ok(updatedProduct);
		}
		return ResponseEntity.notFound().build();
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		productService.deleteProduct(id);
		return ResponseEntity.noContent().build();
	}
	
	@PostMapping("/{id}/purchase")
	public ResponseEntity<Map<String, Object>> purchaseProduct(@PathVariable Long id){
		double billedAmount = productService.processPurchase(id);
		
		if(billedAmount == -1) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "product not found"));
		}
		
		Map<String, Object> result = new HashMap<>();
		
		result.put("biiledAmount", billedAmount);
		result.put("discountApplied", java.time.LocalDate.now().getDayOfMonth() > 22);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}
	
	

}
