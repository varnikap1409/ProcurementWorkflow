package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.SupplierPerformanceDTO;
import org.example.entity.SupplierPerformance;
import org.example.service.SupplierPerformanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier-performance")
public class SupplierPerformanceController {

    @Autowired
    private SupplierPerformanceService performanceService;

    @PostMapping
    public SupplierPerformance createPerformance(
            @Valid @RequestBody SupplierPerformanceDTO dto) {

        return performanceService.createPerformance(dto);
    }

    @GetMapping
    public List<SupplierPerformance> getAllPerformance() {
        return performanceService.getAllPerformance();
    }

    @GetMapping("/{id}")
    public SupplierPerformance getPerformanceById(@PathVariable Long id) {
        return performanceService.getPerformanceById(id);
    }

    @PutMapping("/{id}")
    public SupplierPerformance updatePerformance(
            @PathVariable Long id,
            @Valid @RequestBody SupplierPerformanceDTO dto) {

        return performanceService.updatePerformance(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deletePerformance(@PathVariable Long id) {

        performanceService.deletePerformance(id);

        return "Performance deleted successfully";
    }
}
