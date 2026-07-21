package org.example.service;

import org.example.dto.SupplierDTO;
import org.example.entity.Supplier;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.SupplierRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Override
    public Supplier createSupplier(SupplierDTO dto) {

        if (supplierRepository.findByEmail(dto.getEmail()).isPresent()) {
            throw new DuplicateResourceException("Email already exists");
        }

        if (supplierRepository.findBySupplierCode(dto.getSupplierCode()).isPresent()) {
            throw new DuplicateResourceException("Supplier Code already exists");
        }

        if (supplierRepository.findByGstNumber(dto.getGstNumber()).isPresent()) {
            throw new DuplicateResourceException("GST Number already exists");
        }

        if (supplierRepository.findByPanNumber(dto.getPanNumber()).isPresent()) {
            throw new DuplicateResourceException("PAN Number already exists");
        }

        Supplier supplier = new Supplier();

        supplier.setSupplierCode(dto.getSupplierCode());
        supplier.setSupplierName(dto.getSupplierName());
        supplier.setCompanyName(dto.getCompanyName());
        supplier.setEmail(dto.getEmail());
        supplier.setPhone(dto.getPhone());
        supplier.setAddress(dto.getAddress());
        supplier.setGstNumber(dto.getGstNumber());
        supplier.setPanNumber(dto.getPanNumber());
        supplier.setActive(dto.isActive());

        return supplierRepository.save(supplier);
    }

    @Override
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    @Override
    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found"));
    }

    @Override
    public Supplier updateSupplier(Long id, SupplierDTO dto) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found"));

        supplier.setSupplierName(dto.getSupplierName());
        supplier.setCompanyName(dto.getCompanyName());
        supplier.setPhone(dto.getPhone());
        supplier.setAddress(dto.getAddress());

        return supplierRepository.save(supplier);
    }

    @Override
    public void deleteSupplier(Long id) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found"));

        if (supplier.isActive()) {
            throw new DuplicateResourceException(
                    "Active supplier cannot be deleted");
        }

        supplierRepository.delete(supplier);
    }

    @Override
    public Supplier changeSupplierStatus(Long id, boolean active) {

        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found"));

        supplier.setActive(active);

        return supplierRepository.save(supplier);
    }
}