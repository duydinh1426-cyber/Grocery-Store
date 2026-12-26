package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
    
}
