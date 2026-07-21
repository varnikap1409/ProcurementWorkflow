package org.example.service;

import org.example.dto.SupplierComplianceDTO;
import org.example.entity.SupplierCompliance;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.SupplierComplianceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierComplianceServiceImpl
        implements SupplierComplianceService {

    @Autowired
    private SupplierComplianceRepository repository;

    @Override
    public SupplierCompliance createCompliance(SupplierComplianceDTO dto) {

        SupplierCompliance compliance = new SupplierCompliance();

        compliance.setSupplierCode(dto.getSupplierCode());
        compliance.setComplianceType(dto.getComplianceType());
        compliance.setComplianceStatus(dto.getComplianceStatus());
        compliance.setDocumentName(dto.getDocumentName());
        compliance.setExpiryDate(dto.getExpiryDate());
        compliance.setRemarks(dto.getRemarks());

        return repository.save(compliance);
    }

    @Override
    public List<SupplierCompliance> getAllCompliance() {
        return repository.findAll();
    }

    @Override
    public SupplierCompliance getComplianceById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Compliance record not found"));
    }

    @Override
    public SupplierCompliance updateCompliance(Long id,
                                               SupplierComplianceDTO dto) {

        SupplierCompliance compliance = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Compliance record not found"));

        compliance.setComplianceType(dto.getComplianceType());
        compliance.setComplianceStatus(dto.getComplianceStatus());
        compliance.setDocumentName(dto.getDocumentName());
        compliance.setExpiryDate(dto.getExpiryDate());
        compliance.setRemarks(dto.getRemarks());

        return repository.save(compliance);
    }

    @Override
    public void deleteCompliance(Long id) {

        SupplierCompliance compliance = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Compliance record not found"));

        repository.delete(compliance);
    }

    @Override
    public List<SupplierCompliance> getComplianceBySupplierCode(String supplierCode) {
        return repository.findBySupplierCode(supplierCode);
    }
}