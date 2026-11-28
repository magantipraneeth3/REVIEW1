package com.klu.springmvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.springmvc.client.ApprovalClient;
import com.klu.springmvc.client.PolicyClient;
import com.klu.springmvc.dto.ApprovalRequest;
import com.klu.springmvc.dto.ApprovalResponse;
import com.klu.springmvc.dto.PolicyResponse;
import com.klu.springmvc.entity.Claim;
import com.klu.springmvc.repository.ClaimRepository;

@Service
public class ClaimService {

    private final ClaimRepository claimRepository;
    private final PolicyClient policyClient;
    private final ApprovalClient approvalClient;

    public ClaimService(ClaimRepository claimRepository,
                        PolicyClient policyClient,
                        ApprovalClient approvalClient) {

        this.claimRepository = claimRepository;
        this.policyClient = policyClient;
        this.approvalClient = approvalClient;
    }

    // Test Claim Service -> Policy Service
    public String testPolicyCommunication(Long policyId) {

        PolicyResponse policy = policyClient.getPolicyById(policyId);

        if (policy == null) {
            return "Policy not found";
        }

        return "Policy found: " + policy.getPolicyNumber()
                + " | Customer: " + policy.getCustomerName()
                + " | Status: " + policy.getStatus();
    }

    // Create Claim + Validate Policy + Create Approval
    public Claim createClaim(Claim claim) {

        // 1. Validate policy
        PolicyResponse policy =
                policyClient.getPolicyByNumber(claim.getPolicyNumber());

        if (policy == null) {
            throw new RuntimeException("Policy not found");
        }

        // 2. Check policy status
        if (!"ACTIVE".equalsIgnoreCase(policy.getStatus())) {
            throw new RuntimeException("Policy is not active");
        }

        // 3. Get customer name from Policy Service
        claim.setCustomerName(policy.getCustomerName());

        // 4. Set claim status
        claim.setStatus("PENDING");

        // 5. Save claim
        Claim savedClaim = claimRepository.save(claim);

        // 6. Create Approval Request
        ApprovalRequest request = new ApprovalRequest(
                savedClaim.getId(),
                savedClaim.getClaimNumber(),
                savedClaim.getPolicyNumber(),
                savedClaim.getCustomerName(),
                savedClaim.getClaimAmount(),
                "PENDING",
                "Claim is under review"
        );

        // 7. Send approval request to Approval Service
        ApprovalResponse approval =
                approvalClient.createApproval(request);

        // 8. Return saved claim
        return savedClaim;
    }

    // Get all claims
    public List<Claim> getAllClaims() {
        return claimRepository.findAll();
    }

    // Get claim by ID
    public Claim getClaimById(Long id) {
        return claimRepository.findById(id).orElse(null);
    }

    // Delete claim
    public void deleteClaim(Long id) {
        claimRepository.deleteById(id);
    }

    // Test Claim Service -> Approval Service
    public String testApprovalCommunication(Long approvalId) {

        ApprovalResponse approval =
                approvalClient.getApprovalById(approvalId);

        if (approval == null) {
            return "Approval not found";
        }

        return "Approval found: " + approval.getClaimNumber()
                + " | Status: " + approval.getStatus()
                + " | Remarks: " + approval.getRemarks();
    }
}