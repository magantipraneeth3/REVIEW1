package com.klu.springmvc.dto;

public class ApprovalRequest {

    private Long claimId;
    private String claimNumber;
    private String policyNumber;
    private String customerName;
    private Double claimAmount;
    private String status;
    private String remarks;

    public ApprovalRequest() {
    }

    public ApprovalRequest(Long claimId, String claimNumber,
                           String policyNumber, String customerName,
                           Double claimAmount, String status,
                           String remarks) {
        this.claimId = claimId;
        this.claimNumber = claimNumber;
        this.policyNumber = policyNumber;
        this.customerName = customerName;
        this.claimAmount = claimAmount;
        this.status = status;
        this.remarks = remarks;
    }

    public Long getClaimId() {
        return claimId;
    }

    public void setClaimId(Long claimId) {
        this.claimId = claimId;
    }

    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public Double getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(Double claimAmount) {
        this.claimAmount = claimAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}