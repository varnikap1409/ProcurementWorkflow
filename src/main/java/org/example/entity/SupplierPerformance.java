package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "supplier_performance")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SupplierPerformance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long performanceId;

    @ManyToOne
    @JoinColumn(name = "supplier_id", nullable = false)
    private Supplier supplier;

    @Column(nullable = false)
    private Double rating;

    @Column(nullable = false)
    private Integer qualityScore;

    @Column(nullable = false)
    private Integer deliveryScore;

    @Column(nullable = false)
    private Integer complianceScore;

    @Column(length = 300)
    private String remarks;
}
