package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SupplierComplianceDTO {

    @NotBlank(message = "Supplier Code is required")
    private String supplierCode;

    @NotBlank(message = "Compliance Type is required")
    private String complianceType;

    @NotBlank(message = "Compliance Status is required")
    private String complianceStatus;

    @NotBlank(message = "Document Name is required")
    private String documentName;

    @NotBlank(message = "Expiry Date is required")
    private String expiryDate;

    private String remarks;
}