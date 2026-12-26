package com.khanhduy.grocerystore.entity;

import com.khanhduy.grocerystore.entity.base.BaseEntityAudit;
import com.khanhduy.grocerystore.entity.enums.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "users")
public class User extends BaseEntityAudit {
    
    @NotBlank
    @Column(nullable = false, unique = true)
    @Size(max = 64)
    private String username;

    @NotBlank
    @Column(name = "password_hash", nullable = false)
    @Size(min = 6, max = 255)
    private String passwordHash;

    @NotBlank
    @Column(nullable = false)
    @Size(min = 1, max = 120, message = "Tên nên có từ 1 đến 120 chữ cái")
    private String name;

    @NotNull
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Role role;

    @Column(nullable = false)
    private boolean active;
}
