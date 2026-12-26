package com.khanhduy.grocerystore.entity;

import java.math.BigDecimal;

import com.khanhduy.grocerystore.entity.base.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
@Table(name = "purchase_items", uniqueConstraints = {
        @UniqueConstraint(name = "uq_purchase_product", columnNames = { "purchase_id", "product_id" })
})
public class PurchaseItem extends BaseEntity {

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "purchase_id", nullable = false)
    private Purchase purchase;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @NotBlank
    @Size(min = 1, max = 150, message = "Tên sản phẩm nên có từ 1 đến 150 chữ cái")
    @Column(name = "product_name", nullable = false)
    private String productName;

    @NotBlank
    @Size(max = 30, message = "Không được quá 30 kí tự")
    @Column(nullable = false)
    private String unit;

    @Positive
    @Column(nullable = false)
    private int quantity;

    @NotNull
    @Positive
    @Column(name = "unit_price", nullable = false, precision = 19, scale = 0)
    private BigDecimal unitPrice;
}
