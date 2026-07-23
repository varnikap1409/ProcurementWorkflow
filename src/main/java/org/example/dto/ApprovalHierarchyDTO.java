package org.example.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ApprovalHierarchyDTO {

    @NotNull(message="Department Id is required")
    private Long departmentId;

    @NotNull(message="Approval Level is required")
    @Min(value = 1,message = "Approval Level should start from 1")
    private Integer approvalLevel;

    @NotBlank(message="Approver Role is required")
    private String approverRole;

    @NotNull(message="Minimum Amount is required")
    @DecimalMin(value="0.0",inclusive=true)
    private BigDecimal minAmount;

    @NotNull(message="Maximum Amount is required")
    @DecimalMin(value="0.0",inclusive=true)
    private BigDecimal maxAmount;

    private boolean active;
}
