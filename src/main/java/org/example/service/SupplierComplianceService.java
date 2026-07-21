package org.example.service;

import org.example.dto.SupplierComplianceDTO;
import org.example.entity.SupplierCompliance;

import java.util.List;

public interface SupplierComplianceService {

    SupplierCompliance createCompliance(SupplierComplianceDTO dto);

    List<SupplierCompliance> getAllCompliance();

    SupplierCompliance getComplianceById(Long id);

    SupplierCompliance updateCompliance(Long id,
                                        SupplierComplianceDTO dto);

    void deleteCompliance(Long id);

    List<SupplierCompliance> getComplianceBySupplierCode(String supplierCode);
}