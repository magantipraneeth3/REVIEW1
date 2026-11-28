package com.klu.springmvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.springmvc.entity.Approval;
import com.klu.springmvc.repository.ApprovalRepository;

@Service
public class ApprovalService {

    private final ApprovalRepository approvalRepository;

    public ApprovalService(ApprovalRepository approvalRepository) {
        this.approvalRepository = approvalRepository;
    }

    public Approval createApproval(Approval approval) {
        return approvalRepository.save(approval);
    }

    public List<Approval> getAllApprovals() {
        return approvalRepository.findAll();
    }

    public Approval getApprovalById(Long id) {
        return approvalRepository.findById(id).orElse(null);
    }

    public void deleteApproval(Long id) {
        approvalRepository.deleteById(id);
    }

    public Approval approveClaim(Long id) {

        Approval approval = approvalRepository.findById(id).orElse(null);

        if (approval == null) {
            return null;
        }

        approval.setStatus("APPROVED");
        approval.setRemarks("Claim approved successfully");

        return approvalRepository.save(approval);
    }

    public Approval rejectClaim(Long id) {

        Approval approval = approvalRepository.findById(id).orElse(null);

        if (approval == null) {
            return null;
        }

        approval.setStatus("REJECTED");
        approval.setRemarks("Claim rejected");

        return approvalRepository.save(approval);
    }
}