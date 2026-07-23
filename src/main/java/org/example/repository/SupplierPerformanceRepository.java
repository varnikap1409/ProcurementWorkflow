package org.example.repository;

import org.example.entity.SupplierPerformance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SupplierPerformanceRepository extends JpaRepository<SupplierPerformance, Long> {

    Optional<SupplierPerformance> findBySupplier_SupplierId(Long supplierId);

}
