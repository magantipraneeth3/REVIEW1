package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.springmvc.entity.Policy;

public interface PolicyRepository extends JpaRepository<Policy, Long> {

    Policy findByPolicyNumber(String policyNumber);
}