package com.example.vive01.product.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ProductCreateRequest(
        @NotBlank(message = "Name is required")
        String name,
        @Min(value = 0, message = "Price must be 0 or greater")
        int price,
        @Min(value = 0, message = "Stock must be 0 or greater")
        int stock
) {
}
