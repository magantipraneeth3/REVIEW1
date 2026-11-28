package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.entity.Approval;
import com.klu.springmvc.service.ApprovalService;

@RestController
@RequestMapping("/approvals")
public class ApprovalController {

    private final ApprovalService approvalService;

    public ApprovalController(ApprovalService approvalService) {
        this.approvalService = approvalService;
    }

    @GetMapping("/test")
    public String test() {
        return "Approval Service is working!";
    }

    @PostMapping
    public Approval createApproval(@RequestBody Approval approval) {
        return approvalService.createApproval(approval);
    }

    @GetMapping
    public List<Approval> getAllApprovals() {
        return approvalService.getAllApprovals();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Approval> getApprovalById(@PathVariable Long id) {

        Approval approval = approvalService.getApprovalById(id);

        if (approval == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(approval);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<Approval> approveClaim(@PathVariable Long id) {

        Approval approval = approvalService.approveClaim(id);

        if (approval == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(approval);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<Approval> rejectClaim(@PathVariable Long id) {

        Approval approval = approvalService.rejectClaim(id);

        if (approval == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(approval);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteApproval(@PathVariable Long id) {

        Approval approval = approvalService.getApprovalById(id);

        if (approval == null) {
            return ResponseEntity.notFound().build();
        }

        approvalService.deleteApproval(id);

        return ResponseEntity.ok("Approval deleted successfully");
    }
}