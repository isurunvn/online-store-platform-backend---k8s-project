package com.onlinestore.productservice.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateCategoryRequest {
    @NotBlank(message = "Name cannot be blank")
    @jakarta.validation.constraints.Size(max = 255, message = "Name must be at most 255 characters")
    private String name;
    @jakarta.validation.constraints.Size(max = 255, message = "Description must be at most 255 characters")
    private String description;
}
