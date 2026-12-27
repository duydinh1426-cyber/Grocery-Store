package com.khanhduy.grocerystore.dto.authentication;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RegisterDto {
    
    @NotBlank(message = "Username is required")
    @Size(min = 1, max = 64, message = "Username phải từ 1 đến 64 kí tự")
    @JsonProperty("username")
    private String username;

    @NotBlank(message = "Password is required")
    @Size(min = 6, max = 255, message = "Password tối thiểu 6 kí tự")
    @JsonProperty("password")
    private String password;

    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 120, message = "Name phải từ 1 đến 120 kí tự")
    @JsonProperty("name")
    private String name;
}
