package org.example.repository;

import org.example.entity.SupplierCompliance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierComplianceRepository
        extends JpaRepository<SupplierCompliance, Long> {

    List<SupplierCompliance> findBySupplierCode(String supplierCode);

}