package com.khanhduy.grocerystore.entity;

import java.math.BigDecimal;

import com.khanhduy.grocerystore.entity.base.BaseEntityAudit;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "products")
public class Product extends BaseEntityAudit {
    
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false, unique = true)
    @Size(max = 50, message = "Không được quá 50 kí tự")
    private String barcode;

    @NotBlank
    @Column(nullable = false)
    @Size(min = 1, max = 150, message = "Tên sản phẩm nên có từ 1 đến 150 chữ cái")
    private String name;

    @NotBlank
    @Column(nullable = false)
    @Size(max = 30, message = "Không được quá 30 kí tự")
    private String unit;

    @NotNull
    @Positive
    @Column(nullable = false, precision = 19, scale = 0)
    private BigDecimal price;

    @PositiveOrZero
    @Column(nullable = false)
    private int stock;

    @PositiveOrZero
    @Column(name = "min_stock", nullable = false)
    private int minStock;

    @Column(nullable = false)
    private boolean active;

    @Version
    @Setter(AccessLevel.NONE)
    @Column(nullable = false)
    private Long version;
}
