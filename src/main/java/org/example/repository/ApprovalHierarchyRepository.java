package org.example.repository;

import org.example.entity.ApprovalHierarchy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApprovalHierarchyRepository extends JpaRepository<ApprovalHierarchy,Long> {

    Optional<ApprovalHierarchy> findByDepartment_DepartmentIdAndApprovalLevel(
            Long departmentId,
            Integer approvalLevel
    );

}
