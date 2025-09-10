package com.cts.ecommerce.dto;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductRequest {
    @NotBlank
    private String name;
    private String description;
    @NotNull
    private Double price;
    @NotNull
    private Integer stock;
    private String imageUrl;

    // getters & setters
}
