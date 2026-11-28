package com.klu.springmvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klu.springmvc.entity.Claim;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

}