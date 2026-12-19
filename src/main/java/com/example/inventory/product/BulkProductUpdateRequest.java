package com.example.inventory.product;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record BulkProductUpdateRequest(

    @NotNull
    @Positive
    Long id,

    @NotBlank
    String name,

    @NotBlank
    String sku,

    @NotNull
    @DecimalMin("0.00")
    BigDecimal price,

    @Min(0)
    int quantity

) {}
