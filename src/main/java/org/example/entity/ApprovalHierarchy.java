package org.example.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(
        name = "approval_hierarchy",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"department_id","approvalLevel"})
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalHierarchy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long approvalId;

    @ManyToOne
    @JoinColumn(name="department_id",nullable=false)
    private Department department;

    @Column(nullable=false)
    private Integer approvalLevel;

    @Column(nullable=false)
    private String approverRole;

    @Column(nullable=false)
    private BigDecimal minAmount;

    @Column(nullable=false)
    private BigDecimal maxAmount;

    @Column(nullable=false)
    private boolean active;
}
