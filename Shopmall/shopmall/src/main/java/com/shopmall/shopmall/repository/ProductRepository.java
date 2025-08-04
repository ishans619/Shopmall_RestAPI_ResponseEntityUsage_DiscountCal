package com.shopmall.shopmall.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopmall.shopmall.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
