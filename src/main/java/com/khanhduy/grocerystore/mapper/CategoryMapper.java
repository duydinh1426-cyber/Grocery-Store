package com.khanhduy.grocerystore.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.khanhduy.grocerystore.dto.request.CategoryRequestDto;
import com.khanhduy.grocerystore.dto.response.CategoryResponseDto;
import com.khanhduy.grocerystore.entity.Category;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponseDto toResponseDto(Category category);

    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "name", source = "name")
    Category toEntity(CategoryRequestDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @BeanMapping(
        ignoreByDefault = true,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
        @Mapping(target = "name", source = "name")
    void updateEntity(@MappingTarget Category category, CategoryRequestDto dto);
}
