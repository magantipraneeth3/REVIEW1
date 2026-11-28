package com.klu.springmvc.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.klu.springmvc.dto.PolicyResponse;

@FeignClient(name = "Project-POLICY-SERVICE")
public interface PolicyClient {

    @GetMapping("/policies/{id}")
    PolicyResponse getPolicyById(@PathVariable Long id);

    @GetMapping("/policies/number/{policyNumber}")
    PolicyResponse getPolicyByNumber(@PathVariable String policyNumber);
}