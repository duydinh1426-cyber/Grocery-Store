package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.Sale;

public interface SaleRepository extends JpaRepository<Sale, Long> {
    
}
