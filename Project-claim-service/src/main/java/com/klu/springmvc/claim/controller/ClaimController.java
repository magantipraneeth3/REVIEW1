package com.klu.springmvc.claim.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.entity.Claim;
import com.klu.springmvc.service.ClaimService;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    private final ClaimService claimService;

    public ClaimController(ClaimService claimService) {
        this.claimService = claimService;
    }

    // General test endpoint
    @GetMapping("/test")
    public String test() {
        return "Claim Service is working!";
    }

    // ADMIN-only test endpoint
    @GetMapping("/admin/test")
    public String adminTest() {
        return "Welcome Admin! Role-based authorization is working!";
    }

    // Test communication with Approval Service
    @GetMapping("/test-approval/{id}")
    public String testApprovalCommunication(@PathVariable Long id) {
        return claimService.testApprovalCommunication(id);
    }

    // Test communication with Policy Service
    @GetMapping("/test-policy/{id}")
    public String testPolicyCommunication(@PathVariable Long id) {
        return claimService.testPolicyCommunication(id);
    }

    // Create a new claim
    @PostMapping
    public Claim createClaim(@RequestBody Claim claim) {
        return claimService.createClaim(claim);
    }

    // Get all claims
    @GetMapping
    public List<Claim> getAllClaims() {
        return claimService.getAllClaims();
    }

    // Get claim by ID
    @GetMapping("/{id}")
    public ResponseEntity<Claim> getClaimById(@PathVariable Long id) {

        Claim claim = claimService.getClaimById(id);

        if (claim == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(claim);
    }

    // Delete claim by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteClaim(@PathVariable Long id) {

        Claim claim = claimService.getClaimById(id);

        if (claim == null) {
            return ResponseEntity.notFound().build();
        }

        claimService.deleteClaim(id);

        return ResponseEntity.ok("Claim deleted successfully");
    }
}