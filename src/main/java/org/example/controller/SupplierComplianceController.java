package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.SupplierComplianceDTO;
import org.example.entity.SupplierCompliance;
import org.example.service.SupplierComplianceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compliance")
public class SupplierComplianceController {

    @Autowired
    private SupplierComplianceService service;

    @PostMapping
    public SupplierCompliance createCompliance(
            @Valid @RequestBody SupplierComplianceDTO dto) {

        return service.createCompliance(dto);
    }

    @GetMapping
    public List<SupplierCompliance> getAllCompliance() {
        return service.getAllCompliance();
    }

    @GetMapping("/{id}")
    public SupplierCompliance getComplianceById(@PathVariable Long id) {
        return service.getComplianceById(id);
    }

    @GetMapping("/supplier/{supplierCode}")
    public List<SupplierCompliance> getSupplierCompliance(
            @PathVariable String supplierCode) {

        return service.getComplianceBySupplierCode(supplierCode);
    }

    @PutMapping("/{id}")
    public SupplierCompliance updateCompliance(
            @PathVariable Long id,
            @Valid @RequestBody SupplierComplianceDTO dto) {

        return service.updateCompliance(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteCompliance(@PathVariable Long id) {

        service.deleteCompliance(id);
        return "Compliance deleted successfully";
    }
}