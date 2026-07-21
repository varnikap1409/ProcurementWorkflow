package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "supplier_compliance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierCompliance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long complianceId;

    @Column(nullable = false)
    private String supplierCode;

    @Column(nullable = false)
    private String complianceType;

    @Column(nullable = false)
    private String complianceStatus;

    @Column(nullable = false)
    private String documentName;

    @Column(nullable = false)
    private String expiryDate;

    private String remarks;
}