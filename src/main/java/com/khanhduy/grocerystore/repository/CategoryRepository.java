package com.khanhduy.grocerystore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.khanhduy.grocerystore.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    boolean existsByNameIgnoreCase(Long name);
}
