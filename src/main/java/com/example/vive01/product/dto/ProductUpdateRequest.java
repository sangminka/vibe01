package com.example.vive01.product.dto;

import jakarta.validation.constraints.Min;

public record ProductUpdateRequest(
        @Min(value = 0, message = "Price must be 0 or greater")
        int price,
        @Min(value = 0, message = "Stock must be 0 or greater")
        int stock
) {
}
