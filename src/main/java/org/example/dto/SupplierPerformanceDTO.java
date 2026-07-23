package org.example.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class SupplierPerformanceDTO {

    @NotNull(message = "Supplier Id is required")
    private Long supplierId;

    @NotNull(message = "Rating is required")
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0")
    private Double rating;

    @NotNull(message = "Quality Score is required")
    @Min(0)
    @Max(100)
    private Integer qualityScore;

    @NotNull(message = "Delivery Score is required")
    @Min(0)
    @Max(100)
    private Integer deliveryScore;

    @NotNull(message = "Compliance Score is required")
    @Min(0)
    @Max(100)
    private Integer complianceScore;

    private String remarks;
}
