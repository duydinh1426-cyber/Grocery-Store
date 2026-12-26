package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
    
}
