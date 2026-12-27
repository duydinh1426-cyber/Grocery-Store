package com.khanhduy.grocerystore.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.khanhduy.grocerystore.dto.request.CategoryRequestDto;
import com.khanhduy.grocerystore.dto.response.CategoryResponseDto;
import com.khanhduy.grocerystore.entity.Category;
import com.khanhduy.grocerystore.exception.NotFoundException;
import com.khanhduy.grocerystore.exception.ResourceAlreadyExistsException;
import com.khanhduy.grocerystore.mapper.CategoryMapper;
import com.khanhduy.grocerystore.repository.CategoryRepository;
import com.khanhduy.grocerystore.service.CategoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public List<CategoryResponseDto> getAll() {
        return categoryRepository.findAll()
                .stream()
                .map(categoryMapper::toResponseDto)
                .toList();
    }

    @Override
    @Transactional
    public CategoryResponseDto create(CategoryRequestDto dto) {
        if (categoryRepository.existsByNameIgnoreCase(dto.getName())) {
            throw new ResourceAlreadyExistsException("Tên danh mục đã tồn tại");
        }
        Category savedCategory = categoryRepository.save(categoryMapper.toEntity(dto));
        return categoryMapper.toResponseDto(savedCategory);
    }

    @Override
    @Transactional
    public CategoryResponseDto update(Long id, CategoryRequestDto dto) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        categoryMapper.updateEntity(category, dto);
        Category updatedCategory = categoryRepository.save(category);
        return categoryMapper.toResponseDto(updatedCategory);
    }

    @Override
    public CategoryResponseDto getById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        return categoryMapper.toResponseDto(category);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

}
