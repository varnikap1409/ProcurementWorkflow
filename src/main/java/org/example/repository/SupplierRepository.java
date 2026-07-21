package org.example.repository;

import org.example.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long> {

    // Check duplicate email
    Optional<Supplier> findByEmail(String email);

    // Check duplicate supplier code
    Optional<Supplier> findBySupplierCode(String supplierCode);

    // Check duplicate GST number
    Optional<Supplier> findByGstNumber(String gstNumber);

    // Check duplicate PAN number
    Optional<Supplier> findByPanNumber(String panNumber);

    // Search supplier by supplier name
    Optional<Supplier> findBySupplierName(String supplierName);

    // Check supplier active/inactive
    Optional<Supplier> findBySupplierIdAndActive(Long supplierId, boolean active);

}