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
@Table(name = "suppliers")
public class Supplier extends BaseEntityAudit {
    
    @NotBlank
    @Column(nullable = false)
    @Size(min = 1, max = 150, message = "Tên nhà cung cấp nên có từ 1 đến 150 chữ cái")
    private String name;

    @Size(max = 25, message = "Không được quá 25 kí tự")
    private String phone;

    @Size(max = 255, message = "Không được quá 255 kí tự")
    private String address;

    @Column(nullable = false)
    private boolean active;
}
