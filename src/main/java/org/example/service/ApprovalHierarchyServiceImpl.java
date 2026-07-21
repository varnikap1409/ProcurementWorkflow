package org.example.service;

import org.example.dto.ApprovalHierarchyDTO;
import org.example.entity.ApprovalHierarchy;
import org.example.entity.Department;
import org.example.exception.DuplicateResourceException;
import org.example.exception.ResourceNotFoundException;
import org.example.repository.ApprovalHierarchyRepository;
import org.example.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApprovalHierarchyServiceImpl implements ApprovalHierarchyService {

    @Autowired
    private ApprovalHierarchyRepository approvalRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public ApprovalHierarchy createApproval(ApprovalHierarchyDTO dto) {

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        if(approvalRepository.findByDepartment_DepartmentIdAndApprovalLevel(
                dto.getDepartmentId(),
                dto.getApprovalLevel()).isPresent()){

            throw new DuplicateResourceException(
                    "Approval level already exists for this department");
        }

        if(dto.getMinAmount().compareTo(dto.getMaxAmount())>=0){

            throw new DuplicateResourceException(
                    "Minimum amount should be less than maximum amount");
        }

        ApprovalHierarchy approval=new ApprovalHierarchy();

        approval.setDepartment(department);
        approval.setApprovalLevel(dto.getApprovalLevel());
        approval.setApproverRole(dto.getApproverRole());
        approval.setMinAmount(dto.getMinAmount());
        approval.setMaxAmount(dto.getMaxAmount());
        approval.setActive(dto.isActive());

        return approvalRepository.save(approval);
    }

    @Override
    public List<ApprovalHierarchy> getAllApprovals() {
        return approvalRepository.findAll();
    }

    @Override
    public ApprovalHierarchy getApprovalById(Long id) {

        return approvalRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Approval not found"));
    }

    @Override
    public ApprovalHierarchy updateApproval(Long id,
                                            ApprovalHierarchyDTO dto) {

        ApprovalHierarchy approval=getApprovalById(id);

        approval.setApprovalLevel(dto.getApprovalLevel());
        approval.setApproverRole(dto.getApproverRole());
        approval.setMinAmount(dto.getMinAmount());
        approval.setMaxAmount(dto.getMaxAmount());

        return approvalRepository.save(approval);
    }

    @Override
    public void deleteApproval(Long id) {

        ApprovalHierarchy approval=getApprovalById(id);

        approvalRepository.delete(approval);
    }

    @Override
    public ApprovalHierarchy changeStatus(Long id,
                                          boolean active) {

        ApprovalHierarchy approval=getApprovalById(id);

        approval.setActive(active);

        return approvalRepository.save(approval);
    }
}
