package com.khanhduy.grocerystore.service;

import java.util.List;

import com.khanhduy.grocerystore.dto.request.CategoryRequestDto;
import com.khanhduy.grocerystore.dto.response.CategoryResponseDto;

public interface CategoryService {

    List<CategoryResponseDto> getAll();

    CategoryResponseDto create(CategoryRequestDto categoryReqDto);

    CategoryResponseDto update(Long id, CategoryRequestDto categoryReqDto);

    CategoryResponseDto getById(Long id);

    void delete(Long id);
}
