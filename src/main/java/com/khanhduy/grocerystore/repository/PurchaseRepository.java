package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.Purchase;

public interface PurchaseRepository  extends JpaRepository<Purchase, Long> {
    
}
