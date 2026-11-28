package com.klu.springmvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klu.springmvc.entity.Policy;
import com.klu.springmvc.service.PolicyService;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }
    @GetMapping("/number/{policyNumber}")
    public ResponseEntity<Policy> getPolicyByNumber(
            @PathVariable String policyNumber) {

        Policy policy = policyService.getPolicyByNumber(policyNumber);

        if (policy == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(policy);
    }
    @GetMapping("/test")
    public String test() {
        return "Policy Service is working!";
    }

    @PostMapping
    public Policy createPolicy(@RequestBody Policy policy) {
        return policyService.createPolicy(policy);
    }

    @GetMapping
    public List<Policy> getAllPolicies() {
        return policyService.getAllPolicies();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Policy> getPolicyById(@PathVariable Long id) {

        Policy policy = policyService.getPolicyById(id);

        if (policy == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(policy);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePolicy(@PathVariable Long id) {

        Policy policy = policyService.getPolicyById(id);

        if (policy == null) {
            return ResponseEntity.notFound().build();
        }

        policyService.deletePolicy(id);

        return ResponseEntity.ok("Policy deleted successfully");
    }
}