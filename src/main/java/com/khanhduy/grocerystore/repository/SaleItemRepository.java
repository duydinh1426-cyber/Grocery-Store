package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.SaleItem;

public interface SaleItemRepository extends JpaRepository<SaleItem, Long> {
    
}
