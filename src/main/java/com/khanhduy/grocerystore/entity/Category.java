package com.khanhduy.grocerystore.entity;

import com.khanhduy.grocerystore.entity.base.BaseEntityAudit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "categories")
public class Category extends BaseEntityAudit {
    
    @NotBlank
    @Column(nullable = false, unique = true)
    @Size(min = 1, max = 150, message = "Tên loại nên có từ 1 đến 150 chữ cái")
    private String name;
}
