package com.klu.springmvc.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.klu.springmvc.dto.ApprovalRequest;
import com.klu.springmvc.dto.ApprovalResponse;

@FeignClient(name = "Project-APPROVAL-SERVICE")
public interface ApprovalClient {

    @GetMapping("/approvals/{id}")
    ApprovalResponse getApprovalById(@PathVariable Long id);

    @PostMapping("/approvals")
    ApprovalResponse createApproval(@RequestBody ApprovalRequest request);
}