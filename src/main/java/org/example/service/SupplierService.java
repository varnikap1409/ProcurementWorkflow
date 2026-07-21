package org.example.service;

import org.example.dto.SupplierDTO;
import org.example.entity.Supplier;

import java.util.List;

public interface SupplierService {

    Supplier createSupplier(SupplierDTO dto);

    List<Supplier> getAllSuppliers();

    Supplier getSupplierById(Long id);

    Supplier updateSupplier(Long id, SupplierDTO dto);

    void deleteSupplier(Long id);

    Supplier changeSupplierStatus(Long id, boolean active);
}