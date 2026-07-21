package org.example.service;

import org.example.dto.SupplierPerformanceDTO;
import org.example.entity.SupplierPerformance;

import java.util.List;

public interface SupplierPerformanceService {

    SupplierPerformance createPerformance(SupplierPerformanceDTO dto);

    List<SupplierPerformance> getAllPerformance();

    SupplierPerformance getPerformanceById(Long id);

    SupplierPerformance updatePerformance(Long id,
                                          SupplierPerformanceDTO dto);

    void deletePerformance(Long id);

}
