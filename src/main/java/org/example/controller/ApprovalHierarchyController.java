package org.example.controller;

import jakarta.validation.Valid;
import org.example.dto.ApprovalHierarchyDTO;
import org.example.entity.ApprovalHierarchy;
import org.example.service.ApprovalHierarchyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/approval-hierarchy")
public class ApprovalHierarchyController {

    @Autowired
    private ApprovalHierarchyService approvalService;

    @PostMapping
    public ApprovalHierarchy createApproval(
            @Valid @RequestBody ApprovalHierarchyDTO dto){

        return approvalService.createApproval(dto);
    }

    @GetMapping
    public List<ApprovalHierarchy> getAll(){

        return approvalService.getAllApprovals();
    }

    @GetMapping("/{id}")
    public ApprovalHierarchy getById(
            @PathVariable Long id){

        return approvalService.getApprovalById(id);
    }

    @PutMapping("/{id}")
    public ApprovalHierarchy update(
            @PathVariable Long id,
            @Valid @RequestBody ApprovalHierarchyDTO dto){

        return approvalService.updateApproval(id,dto);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id){

        approvalService.deleteApproval(id);

        return "Approval deleted successfully";
    }

    @PatchMapping("/{id}/status")
    public ApprovalHierarchy changeStatus(
            @PathVariable Long id,
            @RequestParam boolean active){

        return approvalService.changeStatus(id,active);
    }
}
