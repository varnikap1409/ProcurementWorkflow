package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class SupplierDTO {

    @NotBlank(message = "Supplier Code is required")
    private String supplierCode;

    @NotBlank(message = "Supplier Name is required")
    private String supplierName;

    @NotBlank(message = "Company Name is required")
    private String companyName;

    @Email(message = "Invalid Email")
    @NotBlank(message = "Email is required")
    private String email;

    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain 10 digits"
    )
    private String phone;

    @NotBlank(message = "Address is required")
    private String address;

    @Pattern(
            regexp = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[A-Z0-9]{3}$",
            message = "Invalid GST Number"
    )
    private String gstNumber;

    @Pattern(
            regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$",
            message = "Invalid PAN Number"
    )
    private String panNumber;

    private boolean active;
}