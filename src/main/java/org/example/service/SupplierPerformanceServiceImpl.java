package org.example.service;

import org.example.dto.SupplierPerformanceDTO;
import org.example.entity.Supplier;
import org.example.entity.SupplierPerformance;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.SupplierPerformanceRepository;
import org.example.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierPerformanceServiceImpl implements SupplierPerformanceService {

    @Autowired
    private SupplierPerformanceRepository performanceRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public SupplierPerformance createPerformance(SupplierPerformanceDTO dto) {

        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found"));

        if (performanceRepository.findBySupplier_SupplierId(dto.getSupplierId()).isPresent()) {
            throw new DuplicateResourceException(
                    "Performance already exists for this supplier");
        }

        SupplierPerformance performance = new SupplierPerformance();

        performance.setSupplier(supplier);
        performance.setRating(dto.getRating());
        performance.setQualityScore(dto.getQualityScore());
        performance.setDeliveryScore(dto.getDeliveryScore());
        performance.setComplianceScore(dto.getComplianceScore());
        performance.setRemarks(dto.getRemarks());

        return performanceRepository.save(performance);
    }

    @Override
    public List<SupplierPerformance> getAllPerformance() {
        return performanceRepository.findAll();
    }

    @Override
    public SupplierPerformance getPerformanceById(Long id) {

        return performanceRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Performance not found"));
    }

    @Override
    public SupplierPerformance updatePerformance(Long id,
                                                 SupplierPerformanceDTO dto) {

        SupplierPerformance performance = getPerformanceById(id);

        performance.setRating(dto.getRating());
        performance.setQualityScore(dto.getQualityScore());
        performance.setDeliveryScore(dto.getDeliveryScore());
        performance.setComplianceScore(dto.getComplianceScore());
        performance.setRemarks(dto.getRemarks());

        return performanceRepository.save(performance);
    }

    @Override
    public void deletePerformance(Long id) {

        SupplierPerformance performance = getPerformanceById(id);

        performanceRepository.delete(performance);
    }
}
