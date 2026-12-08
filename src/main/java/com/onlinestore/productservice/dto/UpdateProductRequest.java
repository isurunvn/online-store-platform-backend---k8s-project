package com.onlinestore.productservice.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateProductRequest {
    @NotBlank(message = "Name cannot be blank")
    @jakarta.validation.constraints.Size(max = 255, message = "Name must be at most 255 characters")
    private String name;

    @jakarta.validation.constraints.Size(max = 255, message = "Description must be at most 255 characters")
    private String description;

    @jakarta.validation.constraints.Size(max = 1000, message = "Image URL is too long")
    @jakarta.validation.constraints.Pattern(regexp = "^$|^https?://.+", message = "Image URL must start with http:// or https://")
    private String imageUrl;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private BigDecimal price;

    @NotNull(message = "Stock quantity is required")
    @Min(value = 0, message = "Stock quantity cannot be negative")
    private Integer stockQuantity;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}
