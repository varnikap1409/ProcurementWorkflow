package org.example.service;

import org.example.dto.ApprovalHierarchyDTO;
import org.example.entity.ApprovalHierarchy;

import java.util.List;

public interface ApprovalHierarchyService {

    ApprovalHierarchy createApproval(ApprovalHierarchyDTO dto);

    List<ApprovalHierarchy> getAllApprovals();

    ApprovalHierarchy getApprovalById(Long id);

    ApprovalHierarchy updateApproval(Long id,
                                     ApprovalHierarchyDTO dto);

    void deleteApproval(Long id);

    ApprovalHierarchy changeStatus(Long id,
                                   boolean active);
}
